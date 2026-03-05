package memoranda.ui;
import memoranda.scheduling.Scheduler;
import memoranda.ui.App;
import memoranda.ui.TrainerPanel;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.event.ActionEvent;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JToolBar;
import javax.swing.SwingConstants;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;

import memoranda.util.Context;
import memoranda.util.Local;

/**
 * 
 * Copyright (c) 2003 Memoranda Team. http://memoranda.sf.net
 */

/*$Id: WorkPanel.java,v 1.9 2004/04/05 10:05:44 alexeya Exp $*/
public class WorkPanel extends JPanel {
	BorderLayout borderLayout1 = new BorderLayout();
	JToolBar toolBar = new JToolBar();
	JPanel panel = new JPanel();
	CardLayout cardLayout1 = new CardLayout();

	public JButton notesB = new JButton();
	public JButton trainerB = new JButton("Trainers"); //Eyad addition
    public JButton trainerAppointmentsB = new JButton("Appointments");
    public JButton ownerRanksB = new JButton("Ranks");

	// Tab Colors
    private static final Color COLOR_CHARCOAL = new Color(0x44, 0x44, 0x44);
    private static final Color COLOR_SILVER = new Color(0xb8, 0xb8, 0xb8);
    private static final Color COLOR_OLIVE = new Color(0x72, 0xa1, 0x14);
    private static final Color COLOR_LIME = new Color(0x9d, 0xce, 0x0a);
    private static final Color COLOR_SAGE = new Color(0x87, 0x9b, 0x89);

    private static final Color TAB_SELECTED_BG = COLOR_OLIVE;
    private static final Color TAB_UNSELECTED_BG = COLOR_SILVER;
    private static final Color TAB_SELECTED_FG = Color.WHITE;
    private static final Color TAB_UNSELECTED_FG = COLOR_CHARCOAL;

	public DailyItemsPanel dailyItemsPanel = new DailyItemsPanel(this);
	public ResourcesPanel filesPanel = new ResourcesPanel();
	// US137 Task 149: altered to prevent initialization
    public StudentPanel studentsPanel;
	TrainerPanel trainerPanel;
	public TrainerAppointmentsPanel trainerAppointmentsPanel;
	public OwnerRankManagementPanel ownerRankPanel = new OwnerRankManagementPanel();

	public JButton agendaB = new JButton();
	public JButton tasksB = new JButton();
	public JButton eventsB = new JButton();
	public JButton filesB = new JButton();
    public JButton studentsB = new JButton();
	JButton currentB = null;
	Border border1;

	// US137 Task 149: add scheduler from Scheduler.java
	private Scheduler scheduler;

	// US137 Task 149 (updates): adds Scheduler.java class logic
	public WorkPanel(Scheduler scheduler) {
		this.scheduler = scheduler;
		try {
			jbInit();
		} catch (Exception ex) {
			new ExceptionDialog(ex);
		}
	}

	void jbInit() throws Exception {
		border1 =
			BorderFactory.createCompoundBorder(
				BorderFactory.createBevelBorder(
					BevelBorder.LOWERED,
					Color.white,
					Color.white,
					new Color(124, 124, 124),
					new Color(178, 178, 178)),
				BorderFactory.createEmptyBorder(0, 2, 0, 0));

		this.setLayout(borderLayout1);
		toolBar.setOrientation(JToolBar.VERTICAL);
        toolBar.setBackground(TAB_UNSELECTED_BG);

		toolBar.setBorderPainted(false);
		toolBar.setFloatable(false);
		panel.setLayout(cardLayout1);

		// US137 Task 149: Accepts scheduler for a public class
		// and adds the student
		studentsPanel = new StudentPanel(this.scheduler);
		panel.add(studentsPanel, "STUDENTS");

        agendaB.setBackground(TAB_UNSELECTED_BG);
        agendaB.setForeground(TAB_UNSELECTED_FG);
		agendaB.setMaximumSize(new Dimension(60, 80));
		agendaB.setMinimumSize(new Dimension(30, 30));

		agendaB.setFont(new java.awt.Font("Dialog", 1, 10));
		agendaB.setPreferredSize(new Dimension(50, 50));
		agendaB.setBorderPainted(false);
		agendaB.setContentAreaFilled(false);
		agendaB.setFocusPainted(false);
		agendaB.setHorizontalTextPosition(SwingConstants.CENTER);
		agendaB.setText(Local.getString("Agenda"));
		agendaB.setVerticalAlignment(SwingConstants.TOP);
		agendaB.setVerticalTextPosition(SwingConstants.BOTTOM);
		agendaB.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(ActionEvent e) {
				agendaB_actionPerformed(e);
			}
		});
		// agendaB.setIcon(
		// 	new ImageIcon(
		// 		memoranda.ui.AppFrame.class.getResource(
		// 			"/ui/icons/flyingKick.png")));
		java.net.URL url = memoranda.ui.AppFrame.class.getResource("/ui/icons/flyingKick.png");
		ImageIcon icon = new ImageIcon(url);
		java.awt.Image scaled = icon.getImage().getScaledInstance(32, 32, java.awt.Image.SCALE_SMOOTH);
		agendaB.setIcon(new ImageIcon(scaled));
		///

		agendaB.setOpaque(false);
		agendaB.setMargin(new Insets(0, 0, 0, 0));
		agendaB.setSelected(true);

        eventsB.setBackground(TAB_UNSELECTED_BG);
        eventsB.setForeground(TAB_UNSELECTED_FG);
		eventsB.setMaximumSize(new Dimension(60, 80));
		eventsB.setMinimumSize(new Dimension(30, 30));

		eventsB.setFont(new java.awt.Font("Dialog", 1, 10));
		eventsB.setPreferredSize(new Dimension(50, 50));
		eventsB.setBorderPainted(false);
		eventsB.setContentAreaFilled(false);
		eventsB.setFocusPainted(false);
		eventsB.setHorizontalTextPosition(SwingConstants.CENTER);
		eventsB.setText(Local.getString("Events"));
		eventsB.setVerticalAlignment(SwingConstants.TOP);
		eventsB.setVerticalTextPosition(SwingConstants.BOTTOM);
		eventsB.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(ActionEvent e) {
				eventsB_actionPerformed(e);
			}
		});
		
		// eventsB.setIcon(
		// 	new ImageIcon(
		// 		memoranda.ui.AppFrame.class.getResource(
		// 			"/ui/icons/events.png")));
		java.net.URL eventsUrl = memoranda.ui.AppFrame.class.getResource("/ui/icons/katanas.png");
		ImageIcon eventsIcon = new ImageIcon(eventsUrl);
		java.awt.Image eventsScaled = eventsIcon.getImage().getScaledInstance(32, 32, java.awt.Image.SCALE_SMOOTH);
		eventsB.setIcon(new ImageIcon(eventsScaled));
		///
		

		eventsB.setOpaque(false);
		eventsB.setMargin(new Insets(0, 0, 0, 0));
		//eventsB.setSelected(true);

		tasksB.setSelected(true);
		tasksB.setFont(new java.awt.Font("Dialog", 1, 10));
		tasksB.setMargin(new Insets(0, 0, 0, 0));
		tasksB.setIcon(
			new ImageIcon(
				memoranda.ui.AppFrame.class.getResource(
					"/ui/icons/tasks.png")));
		tasksB.setVerticalTextPosition(SwingConstants.BOTTOM);
		tasksB.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(ActionEvent e) {
				tasksB_actionPerformed(e);
			}
		});
		tasksB.setVerticalAlignment(SwingConstants.TOP);
		tasksB.setText(Local.getString("Tasks"));
		tasksB.setHorizontalTextPosition(SwingConstants.CENTER);
		tasksB.setFocusPainted(false);
		tasksB.setBorderPainted(false);
		tasksB.setContentAreaFilled(false);
		tasksB.setPreferredSize(new Dimension(50, 50));
		tasksB.setMinimumSize(new Dimension(30, 30));
		tasksB.setOpaque(false);
		tasksB.setMaximumSize(new Dimension(60, 80));
        tasksB.setBackground(TAB_UNSELECTED_BG);
        tasksB.setForeground(TAB_UNSELECTED_FG);

		notesB.setFont(new java.awt.Font("Dialog", 1, 10));
        notesB.setBackground(TAB_UNSELECTED_BG);
        notesB.setForeground(TAB_UNSELECTED_FG);
		notesB.setBorder(null);
		notesB.setMaximumSize(new Dimension(60, 80));
		notesB.setMinimumSize(new Dimension(30, 30));
		notesB.setOpaque(false);
		notesB.setPreferredSize(new Dimension(60, 50));
		notesB.setBorderPainted(false);
		notesB.setContentAreaFilled(false);
		notesB.setFocusPainted(false);
		notesB.setHorizontalTextPosition(SwingConstants.CENTER);
		notesB.setText(Local.getString("Notes"));
		notesB.setVerticalAlignment(SwingConstants.TOP);
		notesB.setVerticalTextPosition(SwingConstants.BOTTOM);
		notesB.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(ActionEvent e) {
				notesB_actionPerformed(e);
			}
		});
		notesB.setIcon(
			new ImageIcon(
				memoranda.ui.AppFrame.class.getResource(
					"/ui/icons/notes.png")));
		notesB.setMargin(new Insets(0, 0, 0, 0));
		notesB.setSelected(true);
		this.setPreferredSize(new Dimension(1073, 300));

		filesB.setSelected(true);
		filesB.setMargin(new Insets(0, 0, 0, 0));
		filesB.setIcon(
			new ImageIcon(
				memoranda.ui.AppFrame.class.getResource(
					"/ui/icons/files.png")));
		filesB.setVerticalTextPosition(SwingConstants.BOTTOM);
		filesB.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(ActionEvent e) {
				filesB_actionPerformed(e);
			}
		});
		filesB.setFont(new java.awt.Font("Dialog", 1, 10));
		filesB.setVerticalAlignment(SwingConstants.TOP);
		filesB.setText(Local.getString("Resources"));
		filesB.setHorizontalTextPosition(SwingConstants.CENTER);
		filesB.setFocusPainted(false);
		filesB.setBorderPainted(false);
		filesB.setContentAreaFilled(false);
		filesB.setPreferredSize(new Dimension(50, 50));
		filesB.setMinimumSize(new Dimension(30, 30));
		filesB.setOpaque(false);
		filesB.setMaximumSize(new Dimension(60, 80));
        filesB.setBackground(TAB_UNSELECTED_BG);
        filesB.setForeground(TAB_UNSELECTED_FG);

        studentsB.setSelected(true);
        studentsB.setMargin(new Insets(0, 0, 0, 0));
        studentsB.setIcon(
                new ImageIcon(
                        memoranda.ui.AppFrame.class.getResource(
                                "/ui/icons/tasks.png")));
        studentsB.setVerticalTextPosition(SwingConstants.BOTTOM);
        studentsB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(ActionEvent e) {
                studentsB_actionPerformed(e);
            }
        });
        studentsB.setFont(new java.awt.Font("Dialog", 1, 10));
        studentsB.setVerticalAlignment(SwingConstants.TOP);
        studentsB.setText("Students");
        studentsB.setHorizontalTextPosition(SwingConstants.CENTER);
        studentsB.setFocusPainted(false);
        studentsB.setBorderPainted(false);
        studentsB.setContentAreaFilled(false);
        studentsB.setPreferredSize(new Dimension(50, 50));
        studentsB.setMinimumSize(new Dimension(30, 30));
        studentsB.setOpaque(false);
        studentsB.setMaximumSize(new Dimension(60, 80));
        studentsB.setBackground(TAB_UNSELECTED_BG);
        studentsB.setForeground(TAB_UNSELECTED_FG);

		this.add(toolBar, BorderLayout.WEST);
		this.add(panel, BorderLayout.CENTER);
		panel.add(dailyItemsPanel, "DAILYITEMS");
		panel.add(filesPanel, "FILES");
		//panel.add(studentsPanel, "STUDENTS");
		//TrainerPanel trainerPanel = App.getFrame().trainerPanel;
		//panel.add(trainerPanel, "TRAINERS");
		trainerPanel = new TrainerPanel(); // create it
		panel.add(trainerPanel, "TRAINERS"); // add to CardLayout with the key
		trainerAppointmentsPanel = new TrainerAppointmentsPanel(); // use field
		panel.add(trainerAppointmentsPanel, "TRAINER_APPOINTMENTS");
		panel.add(ownerRankPanel, "OWNER_RANKS");
		
		
		toolBar.add(agendaB, null);
		toolBar.add(eventsB, null);
		toolBar.add(tasksB, null);
		toolBar.add(notesB, null);
		toolBar.add(filesB, null);
        	toolBar.add(studentsB, null);
		toolBar.add(trainerB, null);
		toolBar.add(trainerAppointmentsB);
		if (AuthService.isOwner()) {
    		toolBar.add(ownerRanksB, null);
		}

		
		trainerAppointmentsB.setFont(new java.awt.Font("Dialog", 1, 10));
		trainerAppointmentsB.setBackground(TAB_UNSELECTED_BG);
		trainerAppointmentsB.setForeground(TAB_UNSELECTED_FG);
		trainerAppointmentsB.setBorderPainted(false);
		trainerAppointmentsB.setFocusPainted(false);
		trainerAppointmentsB.setContentAreaFilled(false);
		trainerAppointmentsB.setHorizontalTextPosition(SwingConstants.CENTER);
		trainerAppointmentsB.setVerticalTextPosition(SwingConstants.BOTTOM);
		
		trainerAppointmentsB.addActionListener(e -> {
			selectPanel("TRAINER_APPOINTMENTS");
			setCurrentButton(trainerAppointmentsB);
			trainerAppointmentsPanel.refreshTable(); 
			Context.put("CURRENT_PANEL", "TRAINER_APPOINTMENTS");
		});


		trainerB.addActionListener(new java.awt.event.ActionListener() {
			public void actionPerformed(ActionEvent e) {
				selectPanel("TRAINERS");
				setCurrentButton(trainerB);
				Context.put("CURRENT_PANEL", "TRAINERS");
			}
		});
		
		ownerRanksB.addActionListener(e -> {
		ownerRankPanel.refreshAll();
    		selectPanel("OWNER_RANKS");
    		setCurrentButton(ownerRanksB);
    		Context.put("CURRENT_PANEL", "OWNER_RANKS");
		});



		currentB = agendaB;
        // Apply selected style to default tab
        currentB.setBackground(TAB_SELECTED_BG);
        currentB.setForeground(TAB_SELECTED_FG);
		currentB.setOpaque(true);

		toolBar.setBorder(null);
		panel.setBorder(null);
		dailyItemsPanel.setBorder(null);
		filesPanel.setBorder(null);
        studentsPanel.setBorder(null);
	}

	public void selectPanel(String pan) {
		if (pan != null) {
			if (pan.equals("NOTES"))
				notesB_actionPerformed(null);
			else if (pan.equals("TASKS"))
				tasksB_actionPerformed(null);
			else if (pan.equals("EVENTS"))
				eventsB_actionPerformed(null);
			else if (pan.equals("FILES"))
				filesB_actionPerformed(null);
      else if (pan.equals("STUDENTS"))
        studentsB_actionPerformed(null);
			else if (pan.equals("TRAINERS")) {
				System.out.println("TRAINERS PANEL SELECTED");
				cardLayout1.show(panel, "TRAINERS");
			}
			else if (pan.equals("TRAINER_APPOINTMENTS")) {
				cardLayout1.show(panel, "TRAINER_APPOINTMENTS");
			}
			else if (pan.equals("OWNER_RANKS")) {
    				cardLayout1.show(panel, "OWNER_RANKS");
}





		}
	}

	public void agendaB_actionPerformed(ActionEvent e) {
		cardLayout1.show(panel, "DAILYITEMS");
		dailyItemsPanel.selectPanel("AGENDA");
		setCurrentButton(agendaB);
		Context.put("CURRENT_PANEL", "AGENDA");
	}

	public void notesB_actionPerformed(ActionEvent e) {
		cardLayout1.show(panel, "DAILYITEMS");
		dailyItemsPanel.selectPanel("NOTES");
		setCurrentButton(notesB);
		Context.put("CURRENT_PANEL", "NOTES");
	}

	public void tasksB_actionPerformed(ActionEvent e) {
		cardLayout1.show(panel, "DAILYITEMS");
		dailyItemsPanel.selectPanel("TASKS");
		setCurrentButton(tasksB);
		Context.put("CURRENT_PANEL", "TASKS");
	}

	public void eventsB_actionPerformed(ActionEvent e) {
		cardLayout1.show(panel, "DAILYITEMS");
		dailyItemsPanel.selectPanel("EVENTS");
		setCurrentButton(eventsB);
		Context.put("CURRENT_PANEL", "EVENTS");
	}

	public void filesB_actionPerformed(ActionEvent e) {
		cardLayout1.show(panel, "FILES");
		setCurrentButton(filesB);
		Context.put("CURRENT_PANEL", "FILES");
	}

    public void studentsB_actionPerformed(ActionEvent e) {
        cardLayout1.show(panel, "STUDENTS");
        setCurrentButton(studentsB);
        Context.put("CURRENT_PANEL", "STUDENTS");
        studentsPanel.refresh();
    }

	void setCurrentButton(JButton cb) {
        // Reset previous tab to unselected style
        currentB.setBackground(TAB_UNSELECTED_BG);
        currentB.setForeground(TAB_UNSELECTED_FG);
		currentB.setOpaque(false);
		currentB = cb;
        // Apply selected style to new current tab
        currentB.setBackground(TAB_SELECTED_BG);
        currentB.setForeground(TAB_SELECTED_FG);
		currentB.setOpaque(true);
	}
}
