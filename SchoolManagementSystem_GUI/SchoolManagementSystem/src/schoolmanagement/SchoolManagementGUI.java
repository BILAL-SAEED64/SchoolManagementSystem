package schoolmanagement;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Separate Swing interface for the existing School Management System.
 * Existing project classes are used as-is; no original class is modified.
 */
public class SchoolManagementGUI extends JFrame {
    private final StudentManager students = new StudentManager();
    private final TeacherManager teachers = new TeacherManager();
    private final AttendanceManager attendance = new AttendanceManager();
    private final ExamManager exams = new ExamManager();
    private final FeeManager fees = new FeeManager();
    private final ClassSubjectManager academics = new ClassSubjectManager();
    private final LoginManager login = new LoginManager();

    private final Color navy = new Color(25, 40, 70);
    private final Color blue = new Color(48, 105, 180);
    private final Color pale = new Color(244, 247, 251);
    private final Color ink = new Color(35, 48, 65);
    private JPanel content;
    private JLabel pageTitle;
    private JLabel statusLabel;

    public SchoolManagementGUI() {
        super("School Management System");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1080, 700));
        setSize(1220, 780);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        buildShell();
        showDashboard();
    }

    private void buildShell() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(navy);
        sidebar.setPreferredSize(new Dimension(225, 0));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(25, 16, 20, 16));

        JLabel brand = new JLabel("<html><div style='font-size:17px;color:white'><b>SCHOOL</b><br>MANAGEMENT</div></html>");
        brand.setBorder(new EmptyBorder(0, 8, 28, 0));
        sidebar.add(brand);

        addNav(sidebar, "Dashboard", this::showDashboard);
        addNav(sidebar, "Students", () -> showStudents());
        addNav(sidebar, "Teachers", () -> showTeachers());
        addNav(sidebar, "Attendance", () -> showAttendance());
        addNav(sidebar, "Exams & Results", () -> showExams());
        addNav(sidebar, "Fee Management", () -> showFees());
        addNav(sidebar, "Classes & Subjects", () -> showAcademics());
        addNav(sidebar, "Reports", () -> showReports());
        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("<html><span style='color:#b8c6d9;font-size:10px'>JAVA SWING EDITION<br>OOP PROJECT</span></html>");
        footer.setBorder(new EmptyBorder(10, 8, 0, 0));
        sidebar.add(footer);

        JPanel right = new JPanel(new BorderLayout());
        right.setBackground(pale);
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Color.WHITE);
        top.setBorder(new EmptyBorder(18, 28, 18, 28));
        pageTitle = new JLabel("Dashboard");
        pageTitle.setFont(new Font("SansSerif", Font.BOLD, 23));
        pageTitle.setForeground(ink);
        statusLabel = new JLabel("Administrator");
        statusLabel.setForeground(new Color(105, 119, 137));
        top.add(pageTitle, BorderLayout.WEST);
        top.add(statusLabel, BorderLayout.EAST);

        content = new JPanel(new BorderLayout(0, 16));
        content.setBackground(pale);
        content.setBorder(new EmptyBorder(24, 28, 24, 28));
        right.add(top, BorderLayout.NORTH);
        right.add(content, BorderLayout.CENTER);
        add(sidebar, BorderLayout.WEST);
        add(right, BorderLayout.CENTER);
    }

    private void addNav(JPanel sidebar, String text, Runnable action) {
        JButton b = new JButton(text);
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
        b.setPreferredSize(new Dimension(190, 43));
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setForeground(Color.WHITE);
        b.setBackground(navy);
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(false);
        b.setBorder(new EmptyBorder(0, 13, 0, 8));
        b.setFocusPainted(false);
        b.setFont(new Font("SansSerif", Font.PLAIN, 14));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addActionListener(e -> action.run());
        sidebar.add(b);
        sidebar.add(Box.createVerticalStrut(5));
    }

    private void setPage(String title, JComponent panel) {
        pageTitle.setText(title);
        content.removeAll();
        content.add(panel, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }

    private JPanel pagePanel() {
        JPanel p = new JPanel(new BorderLayout(0, 14));
        p.setBackground(pale);
        return p;
    }

    private JPanel cardPanel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)),
                new EmptyBorder(16, 16, 16, 16)));
        return p;
    }

    private JLabel heading(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("SansSerif", Font.BOLD, 16));
        l.setForeground(ink);
        return l;
    }

    private JButton actionButton(String text, Runnable action) {
        JButton b = new JButton(text);
        b.setFocusPainted(false);
        b.setBackground(blue);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setBorder(new EmptyBorder(9, 15, 9, 15));
        b.addActionListener(e -> action.run());
        return b;
    }

    private DefaultTableModel model(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
    }

    private JTable table(DefaultTableModel m) {
        JTable t = new JTable(m);
        t.setRowHeight(29);
        t.setFont(new Font("SansSerif", Font.PLAIN, 13));
        t.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        t.getTableHeader().setBackground(new Color(235, 241, 248));
        t.setSelectionBackground(new Color(218, 232, 250));
        t.setGridColor(new Color(235, 239, 244));
        return t;
    }

    private void showDashboard() {
        JPanel p = pagePanel();
        JPanel cards = new JPanel(new GridLayout(1, 4, 14, 14));
        cards.setOpaque(false);
        cards.add(statCard("TOTAL STUDENTS", String.valueOf(students.all().size()), "Registered students"));
        cards.add(statCard("TOTAL TEACHERS", String.valueOf(teachers.all().size()), "Teaching staff"));
        cards.add(statCard("ATTENDANCE", String.valueOf(attendance.all().size()), "Attendance entries"));
        cards.add(statCard("EXAM RESULTS", String.valueOf(exams.all().size()), "Saved results"));
        p.add(cards, BorderLayout.NORTH);

        JPanel welcome = cardPanel();
        welcome.setLayout(new BoxLayout(welcome, BoxLayout.Y_AXIS));
        JLabel title = heading("Welcome to School Management System");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        JLabel desc = new JLabel("<html><div style='width:650px;color:#66758a;font-size:13px;line-height:1.6'>"
                + "Manage students, teachers, attendance, examinations, fee records, classes and subjects "
                + "from one simple desktop application. This graphical interface uses your existing "
                + "Java OOP manager classes and saved data files.</div></html>");
        desc.setBorder(new EmptyBorder(12, 0, 20, 0));
        welcome.add(title);
        welcome.add(desc);
        JPanel quick = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        quick.setOpaque(false);
        quick.add(actionButton("Manage Students", this::showStudents));
        quick.add(actionButton("Manage Teachers", this::showTeachers));
        quick.add(actionButton("View Reports", this::showReports));
        welcome.add(quick);
        p.add(welcome, BorderLayout.CENTER);
        setPage("Dashboard", p);
    }

    private JPanel statCard(String label, String value, String note) {
        JPanel c = cardPanel();
        JPanel inner = new JPanel();
        inner.setOpaque(false);
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        JLabel l = new JLabel(label);
        l.setForeground(new Color(104, 119, 138));
        l.setFont(new Font("SansSerif", Font.BOLD, 11));
        JLabel v = new JLabel(value);
        v.setForeground(blue);
        v.setFont(new Font("SansSerif", Font.BOLD, 30));
        JLabel n = new JLabel(note);
        n.setForeground(new Color(135, 147, 162));
        n.setFont(new Font("SansSerif", Font.PLAIN, 11));
        inner.add(l); inner.add(Box.createVerticalStrut(9)); inner.add(v);
        inner.add(Box.createVerticalStrut(5)); inner.add(n);
        c.add(inner, BorderLayout.CENTER);
        return c;
    }

    private void showStudents() {
        DefaultTableModel m = model("Student ID", "Name", "Contact", "Class ID");
        for (Student s : students.all()) m.addRow(new Object[]{s.getId(), s.getName(), s.getContact(), s.getClassId()});
        JTable t = table(m);
        JPanel p = pagePanel();
        p.add(heading("Student Records"), BorderLayout.NORTH);
        p.add(new JScrollPane(t), BorderLayout.CENTER);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0)); actions.setOpaque(false);
        actions.add(actionButton("Add Student", () -> {
            JTextField id=f("Student ID"), name=f("Full name"), contact=f("Contact"), cls=f("Class ID");
            if (form("Add Student", new String[]{"Student ID","Full name","Contact","Class ID"}, new JComponent[]{id,name,contact,cls})) {
                if (students.add(new Student(val(id),val(name),val(contact),val(cls)))) { ok("Student added."); showStudents(); }
                else warn("Student ID already exists.");
            }
        }));
        actions.add(actionButton("Update Selected", () -> {
            int r=t.getSelectedRow(); if(r<0){warn("Select a student first.");return;}
            String id=String.valueOf(m.getValueAt(r,0));
            JTextField name=f(String.valueOf(m.getValueAt(r,1))), contact=f(String.valueOf(m.getValueAt(r,2))), cls=f(String.valueOf(m.getValueAt(r,3)));
            if(form("Update Student",new String[]{"Name","Contact","Class ID"},new JComponent[]{name,contact,cls})){
                students.update(id,val(name),val(contact),val(cls));showStudents();
            }
        }));
        actions.add(actionButton("Delete Selected", () -> {
            int r=t.getSelectedRow(); if(r<0){warn("Select a student first.");return;}
            String id=String.valueOf(m.getValueAt(r,0));
            if(confirm("Delete student "+id+"?")){students.remove(id);showStudents();}
        }));
        p.add(actions, BorderLayout.SOUTH);
        setPage("Students", p);
    }

    private void showTeachers() {
        DefaultTableModel m=model("Teacher ID","Name","Contact","Subject");
        for(Teacher x:teachers.all())m.addRow(new Object[]{x.getId(),x.getName(),x.getContact(),x.getSubject()});
        JTable t=table(m); JPanel p=pagePanel(); p.add(heading("Teacher Records"),BorderLayout.NORTH);p.add(new JScrollPane(t),BorderLayout.CENTER);
        JPanel a=new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));a.setOpaque(false);
        a.add(actionButton("Add Teacher",()->{
            JTextField id=f("Teacher ID"),n=f("Full name"),c=f("Contact"),s=f("Assigned subject");
            if(form("Add Teacher",new String[]{"Teacher ID","Name","Contact","Subject"},new JComponent[]{id,n,c,s})){
                if(teachers.add(new Teacher(val(id),val(n),val(c),val(s)))){ok("Teacher added.");showTeachers();}else warn("Teacher ID already exists.");
            }
        }));
        a.add(actionButton("Update Selected",()->{
            int r=t.getSelectedRow();if(r<0){warn("Select a teacher first.");return;}String id=String.valueOf(m.getValueAt(r,0));
            JTextField n=f(String.valueOf(m.getValueAt(r,1))),c=f(String.valueOf(m.getValueAt(r,2))),s=f(String.valueOf(m.getValueAt(r,3)));
            if(form("Update Teacher",new String[]{"Name","Contact","Subject"},new JComponent[]{n,c,s})){teachers.update(id,val(n),val(c),val(s));showTeachers();}
        }));
        a.add(actionButton("Delete Selected",()->{int r=t.getSelectedRow();if(r<0){warn("Select a teacher first.");return;}String id=String.valueOf(m.getValueAt(r,0));if(confirm("Delete teacher "+id+"?")){teachers.remove(id);showTeachers();}}));
        p.add(a,BorderLayout.SOUTH);setPage("Teachers",p);
    }

    private void showAttendance() {
        DefaultTableModel m=model("Student ID","Date","Status");
        for(Attendance a:attendance.all())m.addRow(new Object[]{a.getStudentId(),a.getDate(),a.getStatus()});
        JTable t=table(m); JPanel p=pagePanel();p.add(heading("Attendance Records"),BorderLayout.NORTH);p.add(new JScrollPane(t),BorderLayout.CENTER);
        JPanel a=new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));a.setOpaque(false);
        a.add(actionButton("Record Attendance",()->{
            JTextField id=f("Student ID"),date=f("YYYY-MM-DD");JComboBox<String> status=new JComboBox<>(new String[]{"PRESENT","ABSENT","LATE"});
            if(form("Record Attendance",new String[]{"Student ID","Date","Status"},new JComponent[]{id,date,status})){
                if(students.find(val(id))==null){warn("Student ID does not exist.");return;}
                if(attendance.record(val(id),val(date),String.valueOf(status.getSelectedItem()))){ok("Attendance saved.");showAttendance();}else warn("Attendance already exists for this student and date.");
            }
        }));
        a.add(actionButton("Update Selected",()->{
            int r=t.getSelectedRow();if(r<0){warn("Select an attendance record first.");return;}
            String id=String.valueOf(m.getValueAt(r,0)),date=String.valueOf(m.getValueAt(r,1));
            JComboBox<String> status=new JComboBox<>(new String[]{"PRESENT","ABSENT","LATE"});status.setSelectedItem(m.getValueAt(r,2));
            if(form("Update Attendance",new String[]{"Status"},new JComponent[]{status})){attendance.update(id,date,String.valueOf(status.getSelectedItem()));showAttendance();}
        }));
        p.add(a,BorderLayout.SOUTH);setPage("Attendance",p);
    }

    private void showExams() {
        DefaultTableModel m=model("Student ID","Exam","Subject","Marks","Maximum","Percentage","Grade");
        for(ExamResult r:exams.all())m.addRow(new Object[]{r.getStudentId(),r.getExamName(),r.getSubject(),r.getMarks(),r.getMaxMarks(),String.format("%.2f%%",r.percentage()),r.grade()});
        JTable t=table(m);JPanel p=pagePanel();p.add(heading("Examination & Results"),BorderLayout.NORTH);p.add(new JScrollPane(t),BorderLayout.CENTER);
        JPanel a=new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));a.setOpaque(false);
        a.add(actionButton("Add Result",()->{
            JTextField id=f("Student ID"),exam=f("Exam name"),subject=f("Subject"),marks=f("Marks obtained"),max=f("Maximum marks");
            if(form("Add Exam Result",new String[]{"Student ID","Exam","Subject","Marks","Maximum marks"},new JComponent[]{id,exam,subject,marks,max})){
                try{double ma=Double.parseDouble(val(marks)),mx=Double.parseDouble(val(max));
                    if(students.find(val(id))==null){warn("Student does not exist.");return;}if(mx<=0||ma<0||ma>mx){warn("Enter valid marks (obtained must not exceed maximum).");return;}
                    if(exams.add(new ExamResult(val(id),val(subject),val(exam),ma,mx))){ok("Result saved.");showExams();}else warn("This result already exists.");
                }catch(NumberFormatException ex){warn("Marks must be numeric.");}
            }
        }));
        a.add(actionButton("Update Marks",()->{
            int r=t.getSelectedRow();if(r<0){warn("Select a result first.");return;}
            String id=String.valueOf(m.getValueAt(r,0)),exam=String.valueOf(m.getValueAt(r,1)),sub=String.valueOf(m.getValueAt(r,2));
            JTextField marks=f(String.valueOf(m.getValueAt(r,3)));
            if(form("Update Marks",new String[]{"New marks"},new JComponent[]{marks})){try{double v=Double.parseDouble(val(marks));ExamResult old=exams.find(id,exam,sub);if(old==null||v<0||v>old.getMaxMarks()){warn("Invalid marks.");return;}exams.update(id,exam,sub,v);showExams();}catch(NumberFormatException ex){warn("Enter numeric marks.");}}
        }));
        p.add(a,BorderLayout.SOUTH);setPage("Exams & Results",p);
    }

    private void showFees() {
        DefaultTableModel m=model("Student ID","Description","Due Date","Total","Paid","Balance","Status");
        for(FeeRecord r:fees.all())m.addRow(new Object[]{r.getStudentId(),r.getDescription(),r.getDueDate(),r.getTotalAmount(),r.getAmountPaid(),r.getBalance(),r.getStatus()});
        JTable t=table(m);JPanel p=pagePanel();p.add(heading("Fee Records"),BorderLayout.NORTH);p.add(new JScrollPane(t),BorderLayout.CENTER);
        JPanel a=new JPanel(new FlowLayout(FlowLayout.LEFT,8,0));a.setOpaque(false);
        a.add(actionButton("Create Fee",()->{
            JTextField id=f("Student ID"),desc=f("Description"),due=f("Due date"),total=f("Total amount");
            if(form("Create Fee",new String[]{"Student ID","Description","Due date","Total amount"},new JComponent[]{id,desc,due,total})){
                try{double amount=Double.parseDouble(val(total));if(students.find(val(id))==null){warn("Student does not exist.");return;}if(amount<=0){warn("Amount must be greater than zero.");return;}
                    fees.add(new FeeRecord(val(id),val(desc),val(due),amount,0));ok("Fee record created.");showFees();
                }catch(NumberFormatException ex){warn("Enter a valid amount.");}
            }
        }));
        a.add(actionButton("Record Payment",()->{
            int r=t.getSelectedRow();if(r<0){warn("Select a fee record first.");return;}
            String id=String.valueOf(m.getValueAt(r,0)),desc=String.valueOf(m.getValueAt(r,1)),due=String.valueOf(m.getValueAt(r,2));
            int index=-1;List<FeeRecord> all=fees.all();for(int i=0;i<all.size();i++){FeeRecord f=all.get(i);if(f.getStudentId().equals(id)&&f.getDescription().equals(desc)&&f.getDueDate().equals(due)){index=i;break;}}
            if(index<0){warn("Fee record not found.");return;}JTextField amount=f("Payment amount");
            if(form("Record Payment",new String[]{"Amount"},new JComponent[]{amount})){try{if(fees.pay(index,Double.parseDouble(val(amount)))){ok("Payment saved.");showFees();}else warn("Invalid payment or amount exceeds balance.");}catch(NumberFormatException ex){warn("Enter a valid amount.");}}
        }));
        p.add(a,BorderLayout.SOUTH);setPage("Fee Management",p);
    }

    private void showAcademics() {
        JPanel p=pagePanel();
        JTabbedPane tabs=new JTabbedPane();
        DefaultTableModel cm=model("Class ID","Class Name","Section");for(SchoolClass c:academics.classes())cm.addRow(new Object[]{c.getId(),c.getName(),c.getSection()});
        JTable ct=table(cm);JPanel cp=new JPanel(new BorderLayout(0,10));cp.add(new JScrollPane(ct),BorderLayout.CENTER);
        JPanel ca=new JPanel(new FlowLayout(FlowLayout.LEFT));ca.add(actionButton("Add Class",()->{
            JTextField id=f("Class ID"),name=f("Class name"),sec=f("Section");if(form("Add Class",new String[]{"ID","Name","Section"},new JComponent[]{id,name,sec})){
                if(academics.addClass(new SchoolClass(val(id),val(name),val(sec)))){ok("Class added.");showAcademics();}else warn("Class ID already exists.");
            }}));
        ca.add(actionButton("Update Class",()->{int r=ct.getSelectedRow();if(r<0){warn("Select a class.");return;}String id=String.valueOf(cm.getValueAt(r,0));JTextField n=f(String.valueOf(cm.getValueAt(r,1))),s=f(String.valueOf(cm.getValueAt(r,2)));if(form("Update Class",new String[]{"Name","Section"},new JComponent[]{n,s})){academics.updateClass(id,val(n),val(s));showAcademics();}}));
        ca.add(actionButton("Delete Class",()->{int r=ct.getSelectedRow();if(r<0){warn("Select a class.");return;}String id=String.valueOf(cm.getValueAt(r,0));if(academics.removeClass(id))showAcademics();else warn("Class not found or subjects are linked to it.");}));
        cp.add(ca,BorderLayout.SOUTH);tabs.addTab("Classes",cp);

        DefaultTableModel sm=model("Subject ID","Subject Name","Class ID");for(Subject s:academics.subjects())sm.addRow(new Object[]{s.getId(),s.getName(),s.getClassId()});
        JTable st=table(sm);JPanel sp=new JPanel(new BorderLayout(0,10));sp.add(new JScrollPane(st),BorderLayout.CENTER);
        JPanel sa=new JPanel(new FlowLayout(FlowLayout.LEFT));sa.add(actionButton("Add Subject",()->{
            JTextField id=f("Subject ID"),name=f("Subject name"),cl=f("Class ID");if(form("Add Subject",new String[]{"ID","Name","Class ID"},new JComponent[]{id,name,cl})){
                if(academics.findClass(val(cl))==null){warn("Class does not exist.");return;}
                if(academics.addSubject(new Subject(val(id),val(name),val(cl)))){ok("Subject added.");showAcademics();}else warn("Subject ID already exists.");
            }}));
        sa.add(actionButton("Delete Subject",()->{int r=st.getSelectedRow();if(r<0){warn("Select a subject.");return;}String id=String.valueOf(sm.getValueAt(r,0));if(academics.removeSubject(id))showAcademics();}));
        sp.add(sa,BorderLayout.SOUTH);tabs.addTab("Subjects",sp);
        p.add(tabs,BorderLayout.CENTER);setPage("Classes & Subjects",p);
    }

    private void showReports() {
        JPanel p=pagePanel();p.add(heading("School Reports & Summary"),BorderLayout.NORTH);
        DefaultTableModel m=model("Metric","Value");
        m.addRow(new Object[]{"Total students",students.all().size()});
        m.addRow(new Object[]{"Total teachers",teachers.all().size()});
        m.addRow(new Object[]{"Classes",academics.classes().size()});
        m.addRow(new Object[]{"Subjects",academics.subjects().size()});
        m.addRow(new Object[]{"Attendance entries",attendance.all().size()});
        m.addRow(new Object[]{"Exam results",exams.all().size()});
        double outstanding=fees.all().stream().mapToDouble(FeeRecord::getBalance).sum();
        m.addRow(new Object[]{"Outstanding fees",String.format("%.2f",outstanding)});
        JTable t=table(m);p.add(new JScrollPane(t),BorderLayout.CENTER);
        JPanel bottom=new JPanel(new FlowLayout(FlowLayout.LEFT));bottom.setOpaque(false);
        bottom.add(actionButton("Individual Student Report",()->{
            JTextField id=f("Student ID");if(form("Student Report",new String[]{"Student ID"},new JComponent[]{id})){
                Student s=students.find(val(id));if(s==null){warn("Student not found.");return;}
                StringBuilder out=new StringBuilder(s.toString()).append("\n\nATTENDANCE\n");
                long total=attendance.total(val(id)),present=attendance.count(val(id),"PRESENT");
                out.append("Present: ").append(present).append(" / ").append(total);
                if(total>0)out.append(" (").append(String.format("%.2f%%",present*100.0/total)).append(")");
                out.append("\n\nEXAM RESULTS\n");for(ExamResult r:exams.all())if(r.getStudentId().equalsIgnoreCase(val(id)))out.append(r).append('\n');
                out.append("\nFEES\n");for(FeeRecord f:fees.byStudent(val(id)))out.append(f).append('\n');
                JTextArea area=new JTextArea(out.toString(),18,65);area.setEditable(false);area.setFont(new Font("Monospaced",Font.PLAIN,12));
                JOptionPane.showMessageDialog(this,new JScrollPane(area),"Student Report",JOptionPane.INFORMATION_MESSAGE);
            }
        }));
        p.add(bottom,BorderLayout.SOUTH);setPage("Reports",p);
    }

    private JTextField f(String initial) { return new JTextField(initial, 20); }
    private String val(JTextField f) { return f.getText().trim(); }
    private boolean form(String title,String[] labels,JComponent[] fields) {
        JPanel panel=new JPanel(new GridLayout(labels.length,2,10,10));
        for(int i=0;i<labels.length;i++){panel.add(new JLabel(labels[i]));panel.add(fields[i]);}
        return JOptionPane.showConfirmDialog(this,panel,title,JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE)==JOptionPane.OK_OPTION;
    }
    private void ok(String msg){JOptionPane.showMessageDialog(this,msg,"Success",JOptionPane.INFORMATION_MESSAGE);}
    private void warn(String msg){JOptionPane.showMessageDialog(this,msg,"Notice",JOptionPane.WARNING_MESSAGE);}
    private boolean confirm(String msg){return JOptionPane.showConfirmDialog(this,msg,"Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION;}

    private static void showLogin() {
        LoginManager auth = new LoginManager();
        JTextField username = new JTextField("admin", 18);
        JPasswordField password = new JPasswordField(18);
        JPanel panel = new JPanel(new GridLayout(0,1,6,6));
        panel.add(new JLabel("Username")); panel.add(username);
        panel.add(new JLabel("Password")); panel.add(password);
        while (true) {
            int result=JOptionPane.showConfirmDialog(null,panel,"School Management System - Login",
                    JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
            if(result!=JOptionPane.OK_OPTION)return;
            if(auth.login(username.getText().trim(),new String(password.getPassword()))) {
                SwingUtilities.invokeLater(()->new SchoolManagementGUI().setVisible(true));return;
            }
            JOptionPane.showMessageDialog(null,"Incorrect username or password.","Login Failed",JOptionPane.ERROR_MESSAGE);
            password.setText("");
        }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}
        SwingUtilities.invokeLater(SchoolManagementGUI::showLogin);
    }
}
