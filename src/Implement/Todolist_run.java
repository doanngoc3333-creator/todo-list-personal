package Implement;
import javax.swing.*;
import java.awt.*;
import Implement.MgrTodo;
import Implement.Task;
import Implement.Priority;
import Interface.TodoItem;
import java.time.LocalDate;
public class Todolist_run{
    static boolean showingBin = true;
    public static void refresh(JPanel panel,MgrTodo todo){
        if (showingBin==true){
            renderBin(panel,todo);
        } else if (showingBin == false){
            renderTodo(panel,todo);
        }
    }
    public static void renderTodo(JPanel panel, MgrTodo todo){
        panel.removeAll();
        for(int i=0;i<todo.getTodoList().size();i++){
            TodoItem t = todo.getTodoList().get(i);
            JPanel taskPanel  = new JPanel(new FlowLayout(FlowLayout.LEFT ,0,0));
            taskPanel.setMaximumSize(new Dimension (Integer.MAX_VALUE, 40));
            taskPanel.setMinimumSize(new Dimension(Integer.MIN_VALUE, 40));
            JButton tick = new JButton("V");
            JButton delete = new JButton("X");
            JLabel task = new JLabel();
            if(t.isDone()==true){
                task = new JLabel("<html><s>"+t.toString()+"</s></html>");
            } else{
                task = new JLabel(t.toString());
            }
            taskPanel.add(task);
            int index = i;
            tick.addActionListener(e->{
                todo.markDone(index);
                showingBin = false;
                refresh(panel,todo);
            });
            delete.addActionListener(e1 ->{
                todo.deleteTodo(index);
                refresh(panel,todo);
        });
        taskPanel.add(tick);
        taskPanel.add(delete);
        panel.add(taskPanel);
    }
        panel.revalidate();
        panel.repaint();
}
public static void renderBin(JPanel panel,MgrTodo todo) {
    panel.removeAll();
    for (int i=0;i<todo.getTrash().size();i++){
        TodoItem t = todo.getTrash().get(i);
        JPanel taskPanel = new JPanel(new FlowLayout(FlowLayout.LEFT,0,0));
        taskPanel.setMaximumSize(new Dimension (Integer.MAX_VALUE, 40));
        taskPanel.setMinimumSize(new Dimension(Integer.MIN_VALUE, 40));
        JLabel task = new JLabel(t.toString());
        JButton restore = new JButton("RESTORE");
        int index = i;
        restore.addActionListener(e -> { todo.restoreTrash(index);
            refresh(panel, todo);});
        JButton deleteForever = new JButton("X");
        deleteForever.addActionListener(e->{
            todo.deleteForever(index);
            refresh(panel,todo);
        });
        taskPanel.add(deleteForever);
        taskPanel.add(task);
        taskPanel.add(restore);
        panel.add(taskPanel); }
    panel.revalidate();
    panel.repaint();
    }
    public static void main(String [] args){
        SwingUtilities.invokeLater(() -> {
            // Model + storage
            MgrTodo todo = MgrTodo.getInstance();
            fileText storage = new fileText();
            storage.loadfromFILE(todo);


            JFrame frame = new JFrame("Todo List");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            JPanel listPanel = new JPanel();
            listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
            listPanel.setBackground(Color.LIGHT_GRAY);

            JScrollPane scrollPane = new JScrollPane(listPanel);
            frame.add(scrollPane, BorderLayout.CENTER);

            JButton home = new JButton("HOME");
            JButton bin = new JButton("BIN");
            JTextField input = new JTextField(30);
            JComboBox<Priority> priority = new JComboBox<>(Priority.values());
            JTextField dueDate = new JTextField(10); // user types YYYY-MM-DD
            JButton add = new JButton("ADD");

            JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
            topBar.add(home);
            topBar.add(bin);
            topBar.add(new JLabel("Task:"));
            topBar.add(input);
            topBar.add(new JLabel("Priority:"));
            topBar.add(priority);
            topBar.add(new JLabel("Due (YYYY-MM-DD):"));
            topBar.add(dueDate);
            topBar.add(add);

            frame.add(topBar, BorderLayout.NORTH);
            home.addActionListener(e -> {
                showingBin = false;
                refresh(listPanel, todo);
            });

            bin.addActionListener(e -> {
                showingBin = true;
                refresh(listPanel, todo);
            });

            add.addActionListener(e -> {
                String text = input.getText().trim();
                if (text.isEmpty()) return;

                LocalDate DueDate;
                try {
                    DueDate = LocalDate.parse(dueDate.getText().trim());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Invalid due date. Use format YYYY-MM-DD",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Priority p = (Priority) priority.getSelectedItem();
                todo.addTodo(text, p, DueDate);

                storage.saveToFile(todo);

                input.setText("");
                dueDate.setText("");
                showingBin = false;
                refresh(listPanel, todo);
            });

            showingBin = false;
            refresh(listPanel, todo);

            frame.setSize(1000, 700);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
        }

}