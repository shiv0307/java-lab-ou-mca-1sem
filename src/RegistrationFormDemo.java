import java.awt.*;
import java.awt.event.*;

class RegistrationFormDemo extends Frame
        implements ActionListener {

    Label l1, l2, l3, l4;
    TextField t1, t2;
    CheckboxGroup genderGroup;
    Checkbox male, female;
    Choice course;
    Button submit;
    Label result;

    RegistrationFormDemo() {

        setLayout(null);

        l1 = new Label("Name:");
        l2 = new Label("Password:");
        l3 = new Label("Gender:");
        l4 = new Label("Course:");

        t1 = new TextField();
        t2 = new TextField();
        t2.setEchoChar('*');

        genderGroup = new CheckboxGroup();
        male = new Checkbox("Male", genderGroup, false);
        female = new Checkbox("Female", genderGroup, false);

        course = new Choice();
        course.add("MCA");
        course.add("MBA");
        course.add("M.Tech");

        submit = new Button("Register");
        result = new Label("");

        l1.setBounds(50, 50, 80, 20);
        t1.setBounds(150, 50, 150, 20);

        l2.setBounds(50, 80, 80, 20);
        t2.setBounds(150, 80, 150, 20);

        l3.setBounds(50, 110, 80, 20);
        male.setBounds(150, 110, 60, 20);
        female.setBounds(220, 110, 80, 20);

        l4.setBounds(50, 140, 80, 20);
        course.setBounds(150, 140, 150, 20);

        submit.setBounds(150, 180, 80, 30);
        result.setBounds(50, 230, 300, 20);

        add(l1); add(t1);
        add(l2); add(t2);
        add(l3); add(male); add(female);
        add(l4); add(course);
        add(submit); add(result);

        submit.addActionListener(this);

        MenuBar mb = new MenuBar();
        Menu file = new Menu("File");
        MenuItem exit = new MenuItem("Exit");

        exit.addActionListener(e -> System.exit(0));

        file.add(exit);
        mb.add(file);
        setMenuBar(mb);

        setTitle("Registration Form");
        setSize(400, 300);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        result.setText("Registration Successful");
    }

    public static void main(String[] args) {
        new RegistrationFormDemo();
    }
}
