// License/Copyright Info

// Package Declaration
package view;

// Imports
import controller.MainMenuInterface;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.LayoutManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.Border;

// Top-Level Class Declaration
/**
 * Displays the available board types w/ options and forwards user actions to a
 * {@code MainMenuInterface} listener.
 */
public class MainMenu extends JFrame {
  // Fields
  private MainMenuInterface listener;
  private JButton btnStart = new JButton();
  private JButton btnClear = new JButton();
  private JRadioButton radEnglish = new JRadioButton();
  private JRadioButton radEuropean = new JRadioButton();
  private JRadioButton radDiamond = new JRadioButton();
  private ButtonGroup radGroup1 = new ButtonGroup();

  private static final long serialVersionUID = 1L;

  // Controllers
  private final Map<JButton, Runnable> controllerMap = Map.of(
      this.btnStart, () -> this.listener.onStartButtonClick(),
      this.btnClear, () -> this.listener.onClearButtonClick());

  // Lists & Maps for Components
  /*
   * Collection of {@code JButton}s in use within this window
   */
  private final ArrayList<JButton> buttonList =
      new ArrayList<JButton>(
          List.of(this.btnStart, this.btnClear));
  /*
   * Collection of {@code JRadioButton}s in use within this window
   */
  private final ArrayList<JRadioButton> radButtonList =
      new ArrayList<JRadioButton>(List.of(
          this.radEnglish,
          this.radEuropean,
          this.radDiamond));

  /*
   * Collection of {@code JButton}s with their labels in use within this window
   */
  private final Map<JButton, String> buttonLabelMap = Map.of(
      this.btnStart, "Start Game",
      this.btnClear, "Clear");

  /*
   * Collection of {@code JRadioButton}s with their labels
   */
  private final Map<JRadioButton, String> radLabelMap = Map.of(
      this.radEnglish, "English",
      this.radEuropean, "European",
      this.radDiamond, "Diamond");

  // Constants
  /**
   * {@code Window} TItle of Application Window.
   */
  private static final String FRAME_TITLE = "Main Menu";

  /**
   * {@code Window} Width (x) Pixel Constant.
   */
  private static final int WINDOW_WIDTH = 400;

  /**
   * {@code Window} Height (y) Pixel Constant.
   */
  private static final int WINDOW_HEIGHT = 200;

  /**
   * {@code Border} class Empty Border parameter for outermost outlining around a JFrame.
   */
  private static final int OUTER_BORDER = 12;

  /**
   * {@code Border} class Empty Border parameter for innermost outlining around a JFrame.
   */
  private static final int INNER_BORDER = 6;

  // 4. Bottom Layout Constants
  /**
   * {@code BorderLayout} Horizontal between-components Pixel Gap Constant.
   * Specific for Bottom Layout.
   */
  private static final int BORDERLAYOUT_HORIZONTAL_GAP = 0;

  /**
   * {@code BorderLayout} Vertical between-components Pixel Gap Constant.
   * Specific for Bottom Layout.
   */
  private static final int BORDERLAYOUT_VERTICAL_GAP = 0;

  /**
   * {@code GridLayout} Number of rows to use in Grid Layout.
   */
  private final int rows = radButtonList.size() + 1;

  /**
   * {@code GridLayout} Number of columns to use in Grid Layout.
   */
  private static final int COLUMNS = 1;

  /**
   * {@code FlowLayout} horizontal gap between elements.
   */
  private static final int X_GAP = 8;

  /**
   * {@code FLowLayout} vertical gap between elements.
   */
  private static final int Y_GAP = 0;

  private static final LayoutManager TOP_LAYOUT =
      new BorderLayout(BORDERLAYOUT_HORIZONTAL_GAP, BORDERLAYOUT_VERTICAL_GAP);

  private static final Border TOP_BORDER =
      BorderFactory.createEmptyBorder(
          OUTER_BORDER,
          OUTER_BORDER,
          INNER_BORDER,
          OUTER_BORDER);

  private final LayoutManager centerLayout =
      new GridLayout(rows, COLUMNS);

  private static final Border CENTER_BORDER =
      BorderFactory.createEmptyBorder(
          INNER_BORDER,
          OUTER_BORDER,
          INNER_BORDER,
          OUTER_BORDER);

  private static final LayoutManager BOTTOM_LAYOUT =
      new BorderLayout(BORDERLAYOUT_HORIZONTAL_GAP, BORDERLAYOUT_VERTICAL_GAP);

  private static final Border BOTTOM_BORDER =
      BorderFactory.createEmptyBorder(
          INNER_BORDER,
          OUTER_BORDER,
          OUTER_BORDER,
          OUTER_BORDER);

  private static final LayoutManager BUTTON_LAYOUT =
      new FlowLayout(FlowLayout.CENTER, X_GAP, Y_GAP);

  /**
   * The Primary Constructor for class {@code MainMenu}
   *
   * @param listener The interface to use for forwarding user actions to a controller
   */
  public MainMenu(MainMenuInterface listener) {
    windowSettings();
    buildView();
    this.listener = listener;

    addActionListeners();

    // pack();
    setLocationRelativeTo(null);
  }

  // Custom Functions
  private void windowSettings() {
    // Nullified by {@code 'pack()'}
    setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
    setTitle(FRAME_TITLE);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
  }

  private void buildView() {
    setLayout(new BorderLayout());

    // Top Components
    buildTopComps();

    // Center Components
    buildCenterComps();

    // Bottom Components
    buildBottomComps();
  }

  private void buildTopComps() {
    JPanel welcome = new JPanel(TOP_LAYOUT);
    welcome.setBorder(TOP_BORDER);

    welcome = buildTopPanel();

    add(welcome, BorderLayout.NORTH);
  }

  private void buildCenterComps() {
    JPanel options = new JPanel(centerLayout);
    options.setBorder(CENTER_BORDER);

    JLabel directions = new JLabel("Choose your game mode");
    addJElement(directions, options);
    this.radButtonList.forEach(e -> {
      addElement(e, radGroup1);
      buildButton(this.radLabelMap.get(e), e, options);
    });

    add(options, BorderLayout.CENTER);
  }

  /**
   * Helper method specific to constructing the bottom-most panel.
   */
  private void buildBottomComps() {
    JPanel ops = new JPanel(BOTTOM_LAYOUT);
    ops.setBorder(BOTTOM_BORDER);

    JPanel buttons = buildButtonPanel();
    ops.add(buttons, BorderLayout.CENTER);
    add(ops, BorderLayout.SOUTH);
  }

  private JPanel buildTopPanel() {
    JPanel bannerVar = new JPanel();
    JLabel banner = new JLabel("Welcome to Peg Solitaire!");

    bannerVar.add(banner);
    return bannerVar;
  }

  /**
   * Helper method specific to constructing the panel containing button operations.
   */
  private JPanel buildButtonPanel() {
    JPanel panelVar = new JPanel(BUTTON_LAYOUT);

    this.buttonList.forEach(e -> {
      buildButton(this.buttonLabelMap.get(e), e, panelVar);
    });
    return panelVar;
  }

  /**
   * Creates and assigns all action listeners to their appropriate buttons.
   */
  private void addActionListeners() {
    this.buttonList.forEach(e -> {
      Runnable method = this.controllerMap.get(e);
      e.addActionListener(_ -> method.run());
    });
  }

  /**
   * Auto constructs & adds a Button-object subclass to a provided panel.
   *
   * @param btnName   The object name to use
   * @param btnVar    Class local variable to actively use throughout creation
   * @param panelName The panel to add the button to
   */
  private static void buildButton(
      String btnName,
      AbstractButton btnVar,
      JPanel panelName) {
    btnVar.setText(btnName);
    addJElement(btnVar, panelName);
  }

  /**
   * Helper Method that adds the provided component to the panel.
   *
   * @param compVar   The component variable name
   * @param panelName The panel name
   */
  private static void addJElement(Component compVar, JComponent objName) {
    objName.add(compVar);
  }

  /**
   * Helper Method that adds the provided button to the specified button group.
   *
   * @param compVar     The component variable name
   * @param btnGroupVar The button group variable to tie {@code compVar} to
   */
  private static void addElement(AbstractButton compVar, ButtonGroup btnGroupVar) {
    btnGroupVar.add(compVar);
  }
}