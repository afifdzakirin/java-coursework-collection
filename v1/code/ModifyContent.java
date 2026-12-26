import java.awt.*;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import java.awt.event.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedWriter;
import java.io.FileWriter;

class ModifyContent extends JFrame {

  JButton logoutButton, saveButton;

  JLabel topLabel, IntroLabel;

  JPanel topPanel, SPpanel, button;

  JTextArea SPcontent;

  String userValue, passwordValue, role, account_name, specialization;

  private class LogOutBtnActionListener implements ActionListener {

    @Override
    public void actionPerformed(ActionEvent e) {
      // TODO Auto-generated method stub

      LecturerPage userpage = new LecturerPage(userValue, passwordValue, role, account_name, specialization); // pass
                                                                                                              // data
                                                                                                              // to
                                                                                                              // Userpage.java
      // make page visible to the user
      userpage.setVisible(true);
      dispose();
    }

  }

  public ModifyContent(String userValue, String passwordValue, String role, String account_name,
      String specialization) {

    this.userValue = userValue;
    this.passwordValue = passwordValue;
    this.role = role;
    this.account_name = account_name;
    this.specialization = specialization;

    setTitle("Student Page");
    setSize(700, 550);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new GridLayout(3, 0, 1, 1));

    ArrayList<String> projectSP = new ArrayList<>();

    try (BufferedReader br = new BufferedReader(new FileReader("projects.csv"))) {
      String line;
      while ((line = br.readLine()) != null) {
        String[] values = line.split("//,");

        if (values[4].equals(account_name) && !values[2].equals("-")) {
          projectSP.add(values[0] + " (" + values[1] + ")");
        }

      }
    } catch (IOException e) {
      e.printStackTrace();
    }

    // Initialize list view and buttons
    JList<String> projectSPshow = new JList<>(projectSP.toArray(new String[0]));

    ListSelectionListener listenerSP = new ListSelectionListener() {
      public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
          try (BufferedReader br = new BufferedReader(new FileReader("projects.csv"))) {

            String line;
            String takePrjID = projectSPshow.getSelectedValue().substring(0, 5);
            while ((line = br.readLine()) != null) {
              String[] values = line.split("//,");

              if (takePrjID.equals(values[0])) {
                SPcontent.setText(values[3]);
              }
            }
            br.close();
          } catch (IOException d) {
            d.printStackTrace();
          }
        }
      }

    };

    projectSPshow.addListSelectionListener(listenerSP);

    saveButton = new JButton("Save");
    saveButton.setSize(50, 50);
    saveButton.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {

        try {

          // read the CSV file
          BufferedReader reader = new BufferedReader(new FileReader("projects.csv"));
          List<String[]> lines = new ArrayList<>();
          String line;
          while ((line = reader.readLine()) != null) {
            String[] values = line.split("//,");
            lines.add(values);
          }
          reader.close();

          // edit the specified cell
          for (String[] values : lines) {

            if (values[0].equals(projectSPshow.getSelectedValue().substring(0, 5))) {
              values[3] = SPcontent.getText();
              break;
            }
          }
          // write the changes back to the file
          BufferedWriter writer = new BufferedWriter(new FileWriter("projects.csv"));
          for (String[] values : lines) {
            writer.write(String.join("//,", values));
            writer.newLine();
          }
          writer.close();
        } catch (Exception f) {
          f.printStackTrace();
        }
        JOptionPane.showMessageDialog(null, "Content of Project " + projectSPshow.getSelectedValue().substring(0, 5) + " has been update");

      }
    });

    logoutButton = new JButton("Main Menu");
    logoutButton.setSize(50, 50);
    logoutButton.addActionListener(new LogOutBtnActionListener());

    button = new JPanel();
    button.add(saveButton);
    button.add(logoutButton);

    IntroLabel = new JLabel("Hi Lecturer, " + account_name);
    topLabel = new JLabel("List Projects :");

    topPanel = new JPanel(new GridLayout(2, 0));
    topPanel.add(IntroLabel);
    topPanel.add(topLabel);
    add(topPanel);

    SPpanel = new JPanel(new GridLayout(0, 2));
    SPcontent = new JTextArea();
    SPcontent.setEditable(true);
    SPpanel.add(new JScrollPane(projectSPshow));
    SPpanel.add(SPcontent);
    add(SPpanel);

    add(button);

    setLocationRelativeTo(null);
    setVisible(true);
  }
}
