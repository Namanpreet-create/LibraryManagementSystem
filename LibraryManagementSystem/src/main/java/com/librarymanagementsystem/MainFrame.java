
package com.librarymanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;

import java.awt.*;
import java.sql.SQLException;

public class MainFrame extends JFrame {

    private final Library library = new Library();

    private JTable bookTable;
    private JTable memberTable;
    private JTable borrowTable;

    private JTextField titleField;
    private JTextField authorField;
    private JTextField searchField;

    private JTextField memberNameField;
    private JTextField emailField;

    private JTextField bookIdField;
    private JTextField memberIdField;
    private JTextField recordIdField;

    private JLabel totalBooksLabel;
    private JLabel totalMembersLabel;
    private JLabel borrowedBooksLabel;

    // Application colours
    private final Color NAVY = new Color(25, 45, 75);
    private final Color TEAL = new Color(0, 137, 123);
    private final Color BACKGROUND = new Color(240, 244, 248);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(45, 55, 72);
    private final Color RED = new Color(192, 57, 57);
    private final Color BLUE = new Color(45, 100, 165);

    public MainFrame() {

        setTitle("Library Management System");

        setSize(1100, 700);

        setMinimumSize(new Dimension(850, 550));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        getContentPane().setBackground(BACKGROUND);

        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();

        tabs.setFont(new Font("SansSerif", Font.BOLD, 13));
        tabs.setBackground(WHITE);
        tabs.setForeground(NAVY);

        tabs.addTab("Books", createBookPanel());
        tabs.addTab("Members", createMemberPanel());
        tabs.addTab("Borrow / Return", createBorrowPanel());

        add(tabs, BorderLayout.CENTER);

        add(createFooter(), BorderLayout.SOUTH);

        refreshAll();
    }

    // APPLICATION HEADER
    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(NAVY);

        header.setBorder(
                new EmptyBorder(18, 25, 18, 25)
        );

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));

        titlePanel.setOpaque(false);

        JLabel title = new JLabel(
                "LIBRARY MANAGEMENT SYSTEM"
        );

        title.setFont(
                new Font("SansSerif", Font.BOLD, 22)
        );

        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
                "Manage books, members and borrowing records"
        );

        subtitle.setFont(
                new Font("SansSerif", Font.PLAIN, 12)
        );

        subtitle.setForeground(
                new Color(215, 225, 238)
        );

        titlePanel.add(title);
        titlePanel.add(subtitle);

        JLabel logo = new JLabel("  LMS  ");

        logo.setFont(
                new Font("SansSerif", Font.BOLD, 20)
        );

        logo.setForeground(WHITE);

        logo.setBorder(
                BorderFactory.createLineBorder(TEAL, 2)
        );

        header.add(titlePanel, BorderLayout.WEST);

        header.add(logo, BorderLayout.EAST);

        return header;
    }

    // APPLICATION FOOTER
    private JPanel createFooter() {

        JPanel footer = new JPanel(new BorderLayout());

        footer.setBackground(NAVY);

        footer.setBorder(
                new EmptyBorder(9, 20, 9, 20)
        );

        JLabel text = new JLabel(
                "Library Management System"
        );

        text.setFont(
                new Font("SansSerif", Font.PLAIN, 11)
        );

        text.setForeground(WHITE);

        footer.add(text, BorderLayout.WEST);

        return footer;
    }

    // CREATE COLOURED BUTTONS
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        // Prevent operating system Look and Feel
        // from overriding button colours
        button.setUI(new BasicButtonUI());

        button.setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );

        button.setForeground(Color.WHITE);

        button.setBackground(color);

        button.setOpaque(true);

        button.setContentAreaFilled(true);

        button.setBorderPainted(false);

        button.setFocusPainted(false);

        button.setBorder(
                new EmptyBorder(10, 16, 10, 16)
        );

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // CONTENT PANEL
    private JPanel createContentPanel() {

        JPanel panel = new JPanel(
                new BorderLayout(12, 12)
        );

        panel.setBackground(BACKGROUND);

        panel.setBorder(
                new EmptyBorder(18, 18, 18, 18)
        );

        return panel;
    }

    // SECTION TITLE
    private JLabel createTitle(String text) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("SansSerif", Font.BOLD, 19)
        );

        label.setForeground(NAVY);

        return label;
    }

    // FORM LABEL
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(
                new Font("SansSerif", Font.BOLD, 12)
        );

        label.setForeground(TEXT);

        return label;
    }

    // STYLE TABLES
    private void styleTable(JTable table) {

        table.setRowHeight(34);

        table.setFont(
                new Font("SansSerif", Font.PLAIN, 13)
        );

        table.setForeground(TEXT);

        table.setBackground(WHITE);

        table.setGridColor(
                new Color(220, 228, 235)
        );

        table.setSelectionBackground(
                new Color(204, 232, 228)
        );

        table.setSelectionForeground(NAVY);

        table.setShowVerticalLines(false);

        table.setShowHorizontalLines(true);

        table.setDefaultEditor(Object.class, null);

        // CUSTOM TABLE HEADER
        DefaultTableCellRenderer headerRenderer =
                new DefaultTableCellRenderer();

        headerRenderer.setOpaque(true);

        headerRenderer.setBackground(NAVY);

        headerRenderer.setForeground(WHITE);

        headerRenderer.setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );

        headerRenderer.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        headerRenderer.setBorder(
                BorderFactory.createEmptyBorder(
                        8, 8, 8, 8
                )
        );

        table.getTableHeader().setDefaultRenderer(
                headerRenderer
        );

        table.getTableHeader().setPreferredSize(
                new Dimension(100, 42)
        );

        table.getTableHeader().setReorderingAllowed(false);

        // CENTRE TABLE VALUES
        DefaultTableCellRenderer centerRenderer =
                new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        for (int i = 0; i < table.getColumnCount(); i++) {

            table.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(centerRenderer);
        }
    }

    // DASHBOARD STATISTICS
    private JPanel createDashboard() {

        JPanel dashboard = new JPanel(
                new GridLayout(1, 3, 12, 0)
        );

        dashboard.setOpaque(false);

        totalBooksLabel = new JLabel("0");

        totalMembersLabel = new JLabel("0");

        borrowedBooksLabel = new JLabel("0");

        dashboard.add(
                createStatCard(
                        "TOTAL BOOKS",
                        totalBooksLabel,
                        BLUE
                )
        );

        dashboard.add(
                createStatCard(
                        "TOTAL MEMBERS",
                        totalMembersLabel,
                        TEAL
                )
        );

        dashboard.add(
                createStatCard(
                        "BORROWED BOOKS",
                        borrowedBooksLabel,
                        RED
                )
        );

        return dashboard;
    }

    // STATISTICS CARD
    private JPanel createStatCard(
            String title, JLabel value, Color color) {

        JPanel card = new JPanel(
                new GridLayout(2, 1)
        );

        card.setBackground(color);

        card.setBorder(
                new EmptyBorder(12, 15, 12, 15)
        );

        JLabel heading = new JLabel(title);

        heading.setFont(
                new Font("SansSerif", Font.BOLD, 11)
        );

        heading.setForeground(WHITE);

        value.setFont(
                new Font("SansSerif", Font.BOLD, 27)
        );

        value.setForeground(WHITE);

        card.add(heading);

        card.add(value);

        return card;
    }

    // BOOK MANAGEMENT
    private JPanel createBookPanel() {

        JPanel panel = createContentPanel();

        JPanel top = new JPanel(
                new BorderLayout(10, 12)
        );

        top.setOpaque(false);

        JPanel heading = new JPanel(
                new BorderLayout()
        );

        heading.setOpaque(false);

        heading.add(
                createTitle("Book Management"),
                BorderLayout.WEST
        );

        JPanel statistics = createDashboard();

        // BOOK INPUT FORM
        JPanel form = new JPanel(
                new BorderLayout(12, 12)
        );

        form.setBackground(WHITE);

        form.setBorder(
                new EmptyBorder(18, 18, 18, 18)
        );

        titleField = new JTextField();

        authorField = new JTextField();

        // Input field styling
        Font inputFont = new Font(
                "SansSerif",
                Font.PLAIN,
                14
        );

        titleField.setFont(inputFont);

        authorField.setFont(inputFont);

        titleField.setPreferredSize(
                new Dimension(200, 40)
        );

        authorField.setPreferredSize(
                new Dimension(200, 40)
        );

        // Input labels and fields
        JPanel inputPanel = new JPanel(
                new GridLayout(2, 2, 15, 8)
        );

        inputPanel.setBackground(WHITE);

        inputPanel.add(
                createLabel("Book Title")
        );

        inputPanel.add(
                createLabel("Author")
        );

        inputPanel.add(titleField);

        inputPanel.add(authorField);

        // ACTION BUTTONS
        JButton addButton =
                createButton("Add Book", TEAL);

        JButton updateButton =
                createButton("Update", BLUE);

        JButton deleteButton =
                createButton("Delete", RED);

        JButton clearButton =
                createButton("Clear", NAVY);

        JPanel buttonPanel = new JPanel(
                new GridLayout(1, 4, 12, 0)
        );

        buttonPanel.setBackground(WHITE);

        buttonPanel.add(addButton);

        buttonPanel.add(updateButton);

        buttonPanel.add(deleteButton);

        buttonPanel.add(clearButton);

        // Combine form sections
        form.add(
                inputPanel,
                BorderLayout.CENTER
        );

        form.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        // SEARCH PANEL
        JPanel searchPanel = new JPanel(
                new BorderLayout(10, 0)
        );

        searchPanel.setBackground(WHITE);

        searchPanel.setBorder(
                new EmptyBorder(10, 10, 10, 10)
        );

        searchField = new JTextField();

        searchField.setFont(inputFont);

        JButton searchButton =
                createButton("Search", BLUE);

        JButton showAllButton =
                createButton("Show All", NAVY);

        searchPanel.add(
                searchField,
                BorderLayout.CENTER
        );

        JPanel searchButtons = new JPanel(
                new GridLayout(1, 2, 8, 0)
        );

        searchButtons.setOpaque(false);

        searchButtons.add(searchButton);

        searchButtons.add(showAllButton);

        searchPanel.add(
                searchButtons,
                BorderLayout.EAST
        );

        // UPPER SECTION
        top.add(
                heading,
                BorderLayout.NORTH
        );

        top.add(
                statistics,
                BorderLayout.CENTER
        );

        JPanel upper = new JPanel(
                new BorderLayout(10, 10)
        );

        upper.setOpaque(false);

        upper.add(
                top,
                BorderLayout.NORTH
        );

        upper.add(
                form,
                BorderLayout.CENTER
        );

        upper.add(
                searchPanel,
                BorderLayout.SOUTH
        );

        // BOOK TABLE
        bookTable = new JTable(
                new DefaultTableModel(
                        new String[]{
                                "Book ID",
                                "Title",
                                "Author",
                                "Status"
                        },
                        0
                )
        );

        styleTable(bookTable);

        JPanel tablePanel = new JPanel(
                new BorderLayout()
        );

        tablePanel.setBackground(WHITE);

        tablePanel.setBorder(
                new EmptyBorder(5, 5, 5, 5)
        );

        tablePanel.add(
                new JScrollPane(bookTable),
                BorderLayout.CENTER
        );

        // Add sections to main panel
        panel.add(
                upper,
                BorderLayout.NORTH
        );

        panel.add(
                tablePanel,
                BorderLayout.CENTER
        );

        // BUTTON ACTIONS
        addButton.addActionListener(
                e -> addBook()
        );

        updateButton.addActionListener(
                e -> updateBook()
        );

        deleteButton.addActionListener(
                e -> deleteBook()
        );

        clearButton.addActionListener(
                e -> clearBookFields()
        );

        searchButton.addActionListener(
                e -> searchBooks()
        );

        showAllButton.addActionListener(e -> {

            searchField.setText("");

            refreshAll();
        });

        // TABLE SELECTION
        bookTable.getSelectionModel()
                .addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && bookTable.getSelectedRow() != -1) {

                int row = bookTable.getSelectedRow();

                titleField.setText(
                        bookTable.getValueAt(row, 1).toString()
                );

                authorField.setText(
                        bookTable.getValueAt(row, 2).toString()
                );
            }
        });

        return panel;
    }


    // MEMBER MANAGEMENT
    private JPanel createMemberPanel() {

        JPanel panel = createContentPanel();

        JLabel heading = createTitle(
                "Member Management"
        );

        // MEMBER INPUT FORM
        JPanel form = new JPanel(
                new BorderLayout(12, 12)
        );

        form.setBackground(WHITE);

        form.setBorder(
                new EmptyBorder(18, 18, 18, 18)
        );

        memberNameField = new JTextField();

        emailField = new JTextField();

        // Input field styling
        Font inputFont = new Font(
                "SansSerif",
                Font.PLAIN,
                14
        );

        memberNameField.setFont(inputFont);

        emailField.setFont(inputFont);

        memberNameField.setPreferredSize(
                new Dimension(200, 40)
        );

        emailField.setPreferredSize(
                new Dimension(200, 40)
        );

        // Labels and input fields
        JPanel inputPanel = new JPanel(
                new GridLayout(2, 2, 15, 8)
        );

        inputPanel.setBackground(WHITE);

        inputPanel.add(
                createLabel("Member Name")
        );

        inputPanel.add(
                createLabel("Email Address")
        );

        inputPanel.add(memberNameField);

        inputPanel.add(emailField);

        // ACTION BUTTONS
        JButton addButton =
                createButton("Register Member", TEAL);

        JButton deleteButton =
                createButton("Delete Member", RED);

        JButton clearButton =
                createButton("Clear", NAVY);

        JPanel buttonPanel = new JPanel(
                new GridLayout(1, 3, 12, 0)
        );

        buttonPanel.setBackground(WHITE);

        buttonPanel.add(addButton);

        buttonPanel.add(deleteButton);

        buttonPanel.add(clearButton);

        // Combine form sections
        form.add(
                inputPanel,
                BorderLayout.CENTER
        );

        form.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        // MEMBER TABLE
        memberTable = new JTable(
                new DefaultTableModel(
                        new String[]{
                                "Member ID",
                                "Name",
                                "Email"
                        },
                        0
                )
        );

        styleTable(memberTable);

        JPanel tablePanel = new JPanel(
                new BorderLayout()
        );

        tablePanel.setBackground(WHITE);

        tablePanel.setBorder(
                new EmptyBorder(5, 5, 5, 5)
        );

        tablePanel.add(
                new JScrollPane(memberTable),
                BorderLayout.CENTER
        );

        // UPPER SECTION
        JPanel upper = new JPanel(
                new BorderLayout(10, 12)
        );

        upper.setOpaque(false);

        upper.add(
                heading,
                BorderLayout.NORTH
        );

        upper.add(
                form,
                BorderLayout.CENTER
        );

        panel.add(
                upper,
                BorderLayout.NORTH
        );

        panel.add(
                tablePanel,
                BorderLayout.CENTER
        );

        // BUTTON ACTIONS
        addButton.addActionListener(
                e -> addMember()
        );

        deleteButton.addActionListener(
                e -> deleteMember()
        );

        clearButton.addActionListener(e -> {

            memberNameField.setText("");

            emailField.setText("");

            memberTable.clearSelection();
        });

        return panel;
    }


     // BORROW AND RETURN MANAGEMENT
    private JPanel createBorrowPanel() {

        JPanel panel = createContentPanel();

        JLabel heading = createTitle(
                "Borrow and Return Management"
        );

        // BORROWING INPUT FORM
        JPanel form = new JPanel(
                new BorderLayout(12, 12)
        );

        form.setBackground(WHITE);

        form.setBorder(
                new EmptyBorder(18, 18, 18, 18)
        );

        // Input fields
        bookIdField = new JTextField();

        memberIdField = new JTextField();

        recordIdField = new JTextField();

        Font inputFont = new Font(
                "SansSerif",
                Font.PLAIN,
                14
        );

        bookIdField.setFont(inputFont);

        memberIdField.setFont(inputFont);

        recordIdField.setFont(inputFont);

        bookIdField.setPreferredSize(
                new Dimension(200, 40)
        );

        memberIdField.setPreferredSize(
                new Dimension(200, 40)
        );

        recordIdField.setPreferredSize(
                new Dimension(200, 40)
        );

        // Input labels and fields
        JPanel inputPanel = new JPanel(
                new GridLayout(2, 3, 15, 8)
        );

        inputPanel.setBackground(WHITE);

        inputPanel.add(
                createLabel("Book ID")
        );

        inputPanel.add(
                createLabel("Member ID")
        );

        inputPanel.add(
                createLabel("Borrow Record ID")
        );

        inputPanel.add(bookIdField);

        inputPanel.add(memberIdField);

        inputPanel.add(recordIdField);

        // ACTION BUTTONS
        JButton borrowButton =
                createButton("Borrow Book", TEAL);

        JButton returnButton =
                createButton("Return Book", BLUE);

        JButton refreshButton =
                createButton("Refresh Records", NAVY);

        JPanel buttonPanel = new JPanel(
                new GridLayout(1, 3, 12, 0)
        );

        buttonPanel.setBackground(WHITE);

        buttonPanel.add(borrowButton);

        buttonPanel.add(returnButton);

        buttonPanel.add(refreshButton);

        // Combine form sections
        form.add(
                inputPanel,
                BorderLayout.CENTER
        );

        form.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        // BORROWING RECORDS TABLE
        borrowTable = new JTable(
                new DefaultTableModel(
                        new String[]{
                                "Record ID",
                                "Book Title",
                                "Member",
                                "Borrow Date",
                                "Return Date"
                        },
                        0
                )
        );

        styleTable(borrowTable);

        JPanel tablePanel = new JPanel(
                new BorderLayout()
        );

        tablePanel.setBackground(WHITE);

        tablePanel.setBorder(
                new EmptyBorder(5, 5, 5, 5)
        );

        tablePanel.add(
                new JScrollPane(borrowTable),
                BorderLayout.CENTER
        );

        // UPPER SECTION
        JPanel upper = new JPanel(
                new BorderLayout(10, 12)
        );

        upper.setOpaque(false);

        upper.add(
                heading,
                BorderLayout.NORTH
        );

        upper.add(
                form,
                BorderLayout.CENTER
        );

        panel.add(
                upper,
                BorderLayout.NORTH
        );

        panel.add(
                tablePanel,
                BorderLayout.CENTER
        );

        // BUTTON ACTIONS
        borrowButton.addActionListener(
                e -> borrowBook()
        );

        returnButton.addActionListener(
                e -> returnBook()
        );

        refreshButton.addActionListener(
                e -> refreshAll()
        );

        return panel;
    }

    // BOOK OPERATIONS
    private void addBook() {

        String title = titleField.getText().trim();

        String author = authorField.getText().trim();

        if (title.isEmpty() || author.isEmpty()) {

            showMessage(
                    "Please enter book title and author."
            );

            return;
        }

        try {

            library.addBook(title, author);

            showMessage("Book added successfully.");

            clearBookFields();

            refreshAll();

        } catch (SQLException e) {

            showError(e);
        }
    }

    private void updateBook() {

        int row = bookTable.getSelectedRow();

        if (row == -1) {

            showMessage("Please select a book to update.");

            return;
        }

        String title = titleField.getText().trim();

        String author = authorField.getText().trim();

        if (title.isEmpty() || author.isEmpty()) {

            showMessage("Please enter title and author.");

            return;
        }

        try {

            int id = Integer.parseInt(
                    bookTable.getValueAt(row, 0).toString()
            );

            library.updateBook(id, title, author);

            showMessage("Book updated successfully.");

            refreshAll();

        } catch (Exception e) {

            showError(e);
        }
    }

    private void deleteBook() {

        int row = bookTable.getSelectedRow();

        if (row == -1) {

            showMessage("Please select a book.");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this book?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {

            return;
        }

        try {

            int id = Integer.parseInt(
                    bookTable.getValueAt(row, 0).toString()
            );

            library.deleteBook(id);

            showMessage("Book deleted successfully.");

            clearBookFields();

            refreshAll();

        } catch (Exception e) {

            showError(e);
        }
    }

    private void searchBooks() {

        try {

            String keyword = searchField.getText().trim();

            DefaultTableModel model =
                    (DefaultTableModel) bookTable.getModel();

            model.setRowCount(0);

            for (Book book : library.searchBooks(keyword)) {

                model.addRow(new Object[]{
                        book.getBookId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getStatus()
                });
            }

        } catch (SQLException e) {

            showError(e);
        }
    }

    private void clearBookFields() {

        titleField.setText("");

        authorField.setText("");

        bookTable.clearSelection();
    }

    // MEMBER OPERATIONS
    private void addMember() {

        String name = memberNameField.getText().trim();

        String email = emailField.getText().trim();

        if (name.isEmpty() || email.isEmpty()
                || !email.matches(
                        "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            showMessage(
                    "Please enter a valid name and email."
            );

            return;
        }

        try {

            library.addMember(name, email);

            showMessage("Member registered successfully.");

            memberNameField.setText("");

            emailField.setText("");

            refreshAll();

        } catch (SQLException e) {

            showError(e);
        }
    }

    private void deleteMember() {

        int row = memberTable.getSelectedRow();

        if (row == -1) {

            showMessage("Please select a member.");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this member?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {

            return;
        }

        try {

            int id = Integer.parseInt(
                    memberTable.getValueAt(row, 0).toString()
            );

            library.deleteMember(id);

            showMessage("Member deleted successfully.");

            refreshAll();

        } catch (Exception e) {

            showError(e);
        }
    }

    // BORROW OPERATIONS
    private void borrowBook() {

        String bookText = bookIdField.getText().trim();

        String memberText = memberIdField.getText().trim();

        // Check empty fields
        if (bookText.isEmpty() || memberText.isEmpty()) {

            showMessage(
                    "Please enter both Book ID and Member ID."
            );

            return;
        }

        try {

            int bookId = Integer.parseInt(bookText);

            int memberId = Integer.parseInt(memberText);

            // Check positive numbers
            if (bookId <= 0 || memberId <= 0) {

                showMessage(
                        "Book ID and Member ID must be positive numbers."
                );

                return;
            }

            // Borrow book
            library.borrowBook(bookId, memberId);

            showMessage(
                    "Book borrowed successfully!"
            );

            // Clear fields after success
            bookIdField.setText("");

            memberIdField.setText("");

            // Refresh application data
            refreshAll();

        } catch (NumberFormatException e) {

            showMessage(
                    "Invalid input! Please enter numeric IDs only."
            );

        } catch (SQLException e) {

            showError(e);
        }
    }


    // RETURN OPERATIONS
    private void returnBook() {

        try {

            int recordId = Integer.parseInt(
                    recordIdField.getText().trim()
            );

            library.returnBook(recordId);

            showMessage("Book returned successfully.");

            recordIdField.setText("");

            refreshAll();

        } catch (NumberFormatException e) {

            showMessage(
                    "Please enter a valid Borrow Record ID."
            );

        } catch (SQLException e) {

            showError(e);
        }
    }


    // REFRESH TABLES AND DASHBOARD
    private void refreshAll() {

        try {

            // REFRESH BOOK TABLE
            DefaultTableModel bookModel =
                    (DefaultTableModel) bookTable.getModel();

            bookModel.setRowCount(0);

            for (Book book : library.getBooks()) {

                bookModel.addRow(new Object[]{
                        book.getBookId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getStatus()
                });
            }

            // REFRESH MEMBER TABLE
            DefaultTableModel memberModel =
                    (DefaultTableModel) memberTable.getModel();

            memberModel.setRowCount(0);

            for (Member member : library.getMembers()) {

                memberModel.addRow(new Object[]{
                        member.getMemberId(),
                        member.getName(),
                        member.getEmail()
                });
            }

            // REFRESH BORROW TABLE
            DefaultTableModel borrowModel =
                    (DefaultTableModel) borrowTable.getModel();

            borrowModel.setRowCount(0);

            for (Object[] record : library.getBorrowRecords()) {

                borrowModel.addRow(record);
            }

            // UPDATE DASHBOARD
            totalBooksLabel.setText(
                    String.valueOf(library.getTotalBooks())
            );

            totalMembersLabel.setText(
                    String.valueOf(library.getTotalMembers())
            );

            borrowedBooksLabel.setText(
                    String.valueOf(library.getBorrowedBooks())
            );

        } catch (SQLException e) {

            showError(e);
        }
    }

    // INFORMATION MESSAGE
    private void showMessage(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Library Management System",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // ERROR MESSAGE
    private void showError(Exception e) {
        String message = e.getMessage();
        String friendlyMessage;
        if (e instanceof SQLException) {
            SQLException sqlException = (SQLException) e;
            String sqlState = sqlException.getSQLState();
            if (sqlState != null && sqlState.startsWith("08")) {
                friendlyMessage =
                        "Unable to connect to the database.\n" +
                        "Please check your MySQL server and try again.";
            } else if (sqlState != null && sqlState.startsWith("23")) {
                friendlyMessage =
                        "This operation cannot be completed because " +
                        "the related record does not exist or is already in use.";
            } else if (message != null && !message.isBlank()) {
                // Display application validation messages
                friendlyMessage = message;
            } else {
                friendlyMessage =
                        "A database error occurred. Please try again.";
            }
        } else {
            friendlyMessage =
                    "An unexpected error occurred. Please try again.";
        }
        JOptionPane.showMessageDialog(
                this,
                friendlyMessage,
                "Library Management System",
                JOptionPane.WARNING_MESSAGE
        );
    }

}
