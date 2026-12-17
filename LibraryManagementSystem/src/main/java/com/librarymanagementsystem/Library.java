
package com.librarymanagementsystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Library {

    // Add book without allowing duplicates
    public void addBook(String title, String author)
            throws SQLException {

        String sql =
                "INSERT INTO books (title, author) VALUES (?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, title.trim());
            ps.setString(2, author.trim());
            ps.executeUpdate();

        } catch (SQLException e) {

            if (e.getSQLState() != null &&
                    e.getSQLState().startsWith("23")) {

                throw new SQLException(
                        "This book already exists in the library."
                );
            }

            throw e;
        }
    }

    // Get all books
    public List<Book> getBooks() throws SQLException {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM books ORDER BY book_id";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                books.add(new Book(
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("status")
                ));
            }
        }

        return books;
    }

    // Search books by title or author
    public List<Book> searchBooks(String keyword)
            throws SQLException {

        List<Book> books = new ArrayList<>();

        String sql =
                "SELECT * FROM books " +
                "WHERE title LIKE ? OR author LIKE ? " +
                "ORDER BY book_id";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String search = "%" + keyword.trim() + "%";

            ps.setString(1, search);
            ps.setString(2, search);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    books.add(new Book(
                            rs.getInt("book_id"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getString("status")
                    ));
                }
            }
        }

        return books;
    }

    // Update book
    public void updateBook(int id, String title, String author)
            throws SQLException {

        String sql =
                "UPDATE books SET title=?, author=? WHERE book_id=?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, title.trim());
            ps.setString(2, author.trim());
            ps.setInt(3, id);

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Book not found.");
            }

        } catch (SQLException e) {

            if (e.getSQLState() != null &&
                    e.getSQLState().startsWith("23")) {

                throw new SQLException(
                        "Another book with the same title and author exists."
                );
            }

            throw e;
        }
    }

    // Delete book
    public void deleteBook(int id) throws SQLException {

        String sql = "DELETE FROM books WHERE book_id=?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Book not found.");
            }

        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())) {
                throw new SQLException(
                        "This book has borrowing history and cannot be deleted."
                );
            }

            throw e;
        }
    }

    // Register member
    public void addMember(String name, String email)
            throws SQLException {

        String sql =
                "INSERT INTO members (name, email) VALUES (?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name.trim());
            ps.setString(2, email.trim());
            ps.executeUpdate();

        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())) {
                throw new SQLException(
                        "This email address is already registered."
                );
            }

            throw e;
        }
    }

    // Get all members
    public List<Member> getMembers() throws SQLException {

        List<Member> members = new ArrayList<>();

        String sql = "SELECT * FROM members ORDER BY member_id";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                members.add(new Member(
                        rs.getInt("member_id"),
                        rs.getString("name"),
                        rs.getString("email")
                ));
            }
        }

        return members;
    }

    // Delete member
    public void deleteMember(int id) throws SQLException {

        String sql = "DELETE FROM members WHERE member_id=?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Member not found.");
            }

        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())) {
                throw new SQLException(
                        "This member has borrowing history and cannot be deleted."
                );
            }

            throw e;
        }
    }

    // Borrow book
    public void borrowBook(int bookId, int memberId)
            throws SQLException {

        try (Connection con = DatabaseConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                // Checking whether member exists
                String memberSql =
                        "SELECT member_id FROM members WHERE member_id=?";

                try (PreparedStatement ps =
                        con.prepareStatement(memberSql)) {

                    ps.setInt(1, memberId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                    "Member ID " + memberId +
                                    " does not exist. Please enter a valid Member ID."
                            );
                        }
                    }
                }

                // Checking whether book exists
                String bookSql =
                        "SELECT status FROM books WHERE book_id=?";

                try (PreparedStatement ps =
                        con.prepareStatement(bookSql)) {

                    ps.setInt(1, bookId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                    "Book ID " + bookId +
                                    " does not exist. Please enter a valid Book ID."
                            );
                        }

                        String status = rs.getString("status");

                        if (!"AVAILABLE".equalsIgnoreCase(status)) {
                            throw new SQLException(
                                    "This book is already borrowed and is not available."
                            );
                        }
                    }
                }

                // Updating book status
                String updateBook =
                        "UPDATE books SET status='BORROWED' " +
                        "WHERE book_id=? AND status='AVAILABLE'";

                try (PreparedStatement ps =
                        con.prepareStatement(updateBook)) {

                    ps.setInt(1, bookId);

                    if (ps.executeUpdate() == 0) {
                        throw new SQLException(
                                "This book is no longer available. Please refresh the records."
                        );
                    }
                }

                // Creating borrowing record
                String insertRecord =
                        "INSERT INTO borrow_records " +
                        "(book_id, member_id, borrow_date) " +
                        "VALUES (?, ?, CURDATE())";

                try (PreparedStatement ps =
                        con.prepareStatement(insertRecord)) {

                    ps.setInt(1, bookId);
                    ps.setInt(2, memberId);

                    ps.executeUpdate();
                }

                // Save transaction
                con.commit();

            } catch (SQLException e) {

                con.rollback();

                throw e;

            } finally {

                con.setAutoCommit(true);
            }
        }
    }

    // Return book
    public void returnBook(int recordId) throws SQLException {

        String findRecord =
                "SELECT book_id FROM borrow_records " +
                "WHERE record_id=? AND return_date IS NULL";

        String updateRecord =
                "UPDATE borrow_records SET return_date=CURDATE() " +
                "WHERE record_id=? AND return_date IS NULL";

        String updateBook =
                "UPDATE books SET status='AVAILABLE' WHERE book_id=?";

        try (Connection con = DatabaseConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                int bookId;

                try (PreparedStatement ps =
                        con.prepareStatement(findRecord)) {

                    ps.setInt(1, recordId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                    "Active borrowing record not found."
                            );
                        }

                        bookId = rs.getInt("book_id");
                    }
                }

                try (PreparedStatement ps =
                        con.prepareStatement(updateRecord)) {

                    ps.setInt(1, recordId);

                    if (ps.executeUpdate() == 0) {
                        throw new SQLException("Book already returned.");
                    }
                }

                try (PreparedStatement ps =
                        con.prepareStatement(updateBook)) {

                    ps.setInt(1, bookId);
                    ps.executeUpdate();
                }

                con.commit();

            } catch (SQLException e) {

                con.rollback();
                throw e;

            } finally {

                con.setAutoCommit(true);
            }
        }
    }

    // Get all borrowing records
    public List<Object[]> getBorrowRecords() throws SQLException {

        List<Object[]> records = new ArrayList<>();

        String sql =
                "SELECT br.record_id, b.title, m.name, " +
                "br.borrow_date, br.return_date " +
                "FROM borrow_records br " +
                "JOIN books b ON br.book_id=b.book_id " +
                "JOIN members m ON br.member_id=m.member_id " +
                "ORDER BY br.record_id DESC";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                records.add(new Object[]{
                        rs.getInt("record_id"),
                        rs.getString("title"),
                        rs.getString("name"),
                        rs.getDate("borrow_date"),
                        rs.getDate("return_date")
                });
            }
        }

        return records;
    }

    // Dashboard statistics
    public int getTotalBooks() throws SQLException {

        return getCount("SELECT COUNT(*) FROM books");
    }

    public int getTotalMembers() throws SQLException {

        return getCount("SELECT COUNT(*) FROM members");
    }

    public int getBorrowedBooks() throws SQLException {

        return getCount(
                "SELECT COUNT(*) FROM books WHERE status='BORROWED'"
        );
    }

    private int getCount(String sql) throws SQLException {

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 0;
    }
}
