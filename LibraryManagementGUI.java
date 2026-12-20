package ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import model.Book;
import service.LibraryService;

public class LibraryManagementGUI extends JFrame {
    private final LibraryService service = new LibraryService();
    private JTextField txtId, txtTitle, txtAuthor, txtCategory;
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel countLabel, availableLabel, issuedLabel;

    private final Color navy = new Color(28, 37, 65);
    private final Color purple = new Color(109, 40, 217);
    private final Color teal = new Color(13, 148, 136);
    private final Color background = new Color(245, 247, 255);

    public LibraryManagementGUI() {
        setTitle("Library Management System");
        setSize(1120, 720);
        setMinimumSize(new Dimension(900, 620));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(background);
        setLayout(new BorderLayout(0, 0));

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);

        addSampleBooks();
        refreshTable();
        setVisible(true);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setBorder(new EmptyBorder(22, 28, 22, 28));

        JPanel titleBox = new JPanel(new GridLayout(2, 1, 0, 5));
        titleBox.setOpaque(false);
        JLabel title = new JLabel("📚  LIBRARY MANAGEMENT SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        JLabel subtitle = new JLabel("Organize books • Manage lending • Keep knowledge flowing");
        subtitle.setForeground(new Color(203, 213, 225));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        titleBox.add(title);
        titleBox.add(subtitle);

        JLabel tag = new JLabel("BOOK DESK");
        tag.setOpaque(true);
        tag.setBackground(new Color(49, 57, 91));
        tag.setForeground(new Color(196, 181, 253));
        tag.setFont(new Font("Segoe UI", Font.BOLD, 12));
        tag.setBorder(new EmptyBorder(10, 15, 10, 15));
        header.add(titleBox, BorderLayout.WEST);
        header.add(tag, BorderLayout.EAST);
        return header;
    }

    private JPanel createMainContent() {
        JPanel content = new JPanel(new BorderLayout(18, 18));
        content.setOpaque(false);
        content.setBorder(new EmptyBorder(20, 24, 12, 24));

        JPanel stats = new JPanel(new GridLayout(1, 3, 14, 0));
        stats.setOpaque(false);
        countLabel = new JLabel("0", SwingConstants.CENTER);
        availableLabel = new JLabel("0", SwingConstants.CENTER);
        issuedLabel = new JLabel("0", SwingConstants.CENTER);
        stats.add(statCard("TOTAL BOOKS", countLabel, purple));
        stats.add(statCard("AVAILABLE", availableLabel, teal));
        stats.add(statCard("ISSUED", issuedLabel, new Color(234, 88, 12)));

        JPanel lower = new JPanel(new BorderLayout(16, 0));
        lower.setOpaque(false);
        lower.add(createFormPanel(), BorderLayout.WEST);
        lower.add(createTablePanel(), BorderLayout.CENTER);

        content.add(stats, BorderLayout.NORTH);
        content.add(lower, BorderLayout.CENTER);
        return content;
    }

    private JPanel statCard(String heading, JLabel number, Color accent) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 5, 0, 0, accent),
            new EmptyBorder(13, 16, 13, 16)));
        JLabel label = new JLabel(heading);
        label.setForeground(new Color(100, 116, 139));
        label.setFont(new Font("Segoe UI", Font.BOLD, 11));
        number.setForeground(accent);
        number.setFont(new Font("Segoe UI", Font.BOLD, 27));
        card.add(label, BorderLayout.NORTH);
        card.add(number, BorderLayout.CENTER);
        return card;
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(300, 0));
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel heading = new JLabel("Book Information");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(navy);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(heading);
        panel.add(Box.createVerticalStrut(17));

        txtId = addField(panel, "Book ID", "Example: B101");
        txtTitle = addField(panel, "Book Title", "Enter book title");
        txtAuthor = addField(panel, "Author", "Enter author name");
        txtCategory = addField(panel, "Category", "e.g. Science, Fiction");

        panel.add(Box.createVerticalStrut(15));
        addButton(panel, "＋  Add Book", purple, this::addBook);
        addButton(panel, "✎  Update Book", new Color(37, 99, 235), this::updateBook);
        addButton(panel, "⌕  Search Book", teal, this::searchBook);
        addButton(panel, "↗  Issue Book", new Color(234, 88, 12), this::issueBook);
        addButton(panel, "↙  Return Book", new Color(5, 150, 105), this::returnBook);
        addButton(panel, "✕  Delete Book", new Color(220, 38, 38), this::deleteBook);
        addButton(panel, "Clear Fields", new Color(71, 85, 105), this::clearFields);
        return panel;
    }

    private JTextField addField(JPanel panel, String labelText, String hint) {
        JLabel label = new JLabel(labelText);
        label.setForeground(new Color(51, 65, 85));
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(203, 213, 225)),
            new EmptyBorder(5, 8, 5, 8)));
        field.setToolTipText(hint);
        panel.add(field);
        panel.add(Box.createVerticalStrut(11));
        return field;
    }

    private void addButton(JPanel panel, String text, Color color, Runnable action) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        button.addActionListener(e -> action.run());
        panel.add(button);
        panel.add(Box.createVerticalStrut(7));
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(17, 17, 17, 17));

        JLabel heading = new JLabel("Book Collection");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(navy);

        String[] columns = {"Book ID", "Title", "Author", "Category", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(31);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setSelectionBackground(new Color(221, 214, 254));
        table.setSelectionForeground(navy);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.getTableHeader().setBackground(navy);
        table.getTableHeader().setForeground(Color.WHITE);
        table.setGridColor(new Color(226, 232, 240));
        table.setFillsViewportHeight(true);
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int row = table.getSelectedRow();
                txtId.setText(tableModel.getValueAt(row, 0).toString());
                txtTitle.setText(tableModel.getValueAt(row, 1).toString());
                txtAuthor.setText(tableModel.getValueAt(row, 2).toString());
                txtCategory.setText(tableModel.getValueAt(row, 3).toString());
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(226, 232, 240)));
        panel.add(heading, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(navy);
        footer.setBorder(new EmptyBorder(9, 24, 9, 24));
        JLabel left = new JLabel("LIBRARY DESK  |  Java Swing Project");
        left.setForeground(new Color(203, 213, 225));
        left.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        JLabel right = new JLabel("Read. Learn. Grow.");
        right.setForeground(new Color(196, 181, 253));
        right.setFont(new Font("Segoe UI", Font.BOLD, 11));
        footer.add(left, BorderLayout.WEST);
        footer.add(right, BorderLayout.EAST);
        return footer;
    }

    private void addSampleBooks() {
        service.addBook(new Book("B101", "Clean Code", "Robert C. Martin", "Programming"));
        service.addBook(new Book("B102", "The Alchemist", "Paulo Coelho", "Fiction"));
        service.addBook(new Book("B103", "Introduction to Algorithms", "Cormen", "Computer Science"));
    }

    private boolean validateInput() {
        if (txtId.getText().trim().isEmpty() || txtTitle.getText().trim().isEmpty()
                || txtAuthor.getText().trim().isEmpty() || txtCategory.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all book information.");
            return false;
        }
        return true;
    }

    private void addBook() {
        if (!validateInput()) return;
        Book book = new Book(txtId.getText().trim(), txtTitle.getText().trim(),
                txtAuthor.getText().trim(), txtCategory.getText().trim());
        if (service.addBook(book)) {
            refreshTable(); clearFields();
            JOptionPane.showMessageDialog(this, "Book added successfully!");
        } else JOptionPane.showMessageDialog(this, "This Book ID already exists.");
    }

    private void updateBook() {
        if (!validateInput()) return;
        boolean done = service.updateBook(txtId.getText().trim(), txtTitle.getText().trim(),
                txtAuthor.getText().trim(), txtCategory.getText().trim());
        if (done) { refreshTable(); clearFields(); }
        else JOptionPane.showMessageDialog(this, "Book not found.");
    }

    private void searchBook() {
        String id = txtId.getText().trim();
        Book book = service.searchBook(id);
        if (book == null) { JOptionPane.showMessageDialog(this, "Book not found."); return; }
        txtTitle.setText(book.getTitle());
        txtAuthor.setText(book.getAuthor());
        txtCategory.setText(book.getCategory());
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if (tableModel.getValueAt(i, 0).toString().equalsIgnoreCase(id)) {
                table.setRowSelectionInterval(i, i); break;
            }
        }
    }

    private void issueBook() {
        if (service.issueBook(txtId.getText().trim())) {
            refreshTable(); JOptionPane.showMessageDialog(this, "Book issued successfully.");
        } else JOptionPane.showMessageDialog(this, "Book not found or already issued.");
    }

    private void returnBook() {
        if (service.returnBook(txtId.getText().trim())) {
            refreshTable(); JOptionPane.showMessageDialog(this, "Book returned successfully.");
        } else JOptionPane.showMessageDialog(this, "Book not found or not currently issued.");
    }

    private void deleteBook() {
        if (service.deleteBook(txtId.getText().trim())) {
            refreshTable(); clearFields(); JOptionPane.showMessageDialog(this, "Book deleted.");
        } else JOptionPane.showMessageDialog(this, "Book not found. Issued books cannot be deleted.");
    }

    private void clearFields() {
        txtId.setText(""); txtTitle.setText(""); txtAuthor.setText(""); txtCategory.setText("");
        table.clearSelection();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        int available = 0, issued = 0;
        for (Book book : service.getAllBooks()) {
            String status = book.isIssued() ? "Issued" : "Available";
            if (book.isIssued()) issued++; else available++;
            tableModel.addRow(new Object[]{book.getBookId(), book.getTitle(),
                    book.getAuthor(), book.getCategory(), status});
        }
        countLabel.setText(String.valueOf(service.getAllBooks().size()));
        availableLabel.setText(String.valueOf(available));
        issuedLabel.setText(String.valueOf(issued));
    }
}
