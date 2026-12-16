// License/Copyright Info

// Package Declaration
package view;

// Imports
import controller.GameInterface;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.LayoutManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.border.Border;

// Top-Level Class Declaration
/**
 * Displays the live game board and forwards user actions to a {@code GameInterface} listener.
 */
public class GameView extends JFrame {
  // Fields
  private GameInterface listener;
  private JButton btnNewGame = new JButton();

  private static final long serialVersionUID = 1L;

  // Controllers
  private final Map<JButton, Runnable> controllerMap = Map.of(
      this.btnNewGame, () -> this.listener.onNewGameButtonClick());

  // Lists & Maps for Components
  /*
   * Collection of {@code JButton}s in use
   */
  private final ArrayList<JButton> buttonList =
      new ArrayList<JButton>(List.of(
          this.btnNewGame));

  /*
   * Collection of {@code JButton}s with their labels in use
   */
  private final Map<JButton, String> buttonLabelMap = Map.of(
      this.btnNewGame, "New Game");

  // Constants
  /**
   * {@code Window} TItle of Application Window.
   */
  private static final String FRAME_TITLE = "Live Game";

  /**
   * {@code Window} Width (x) Pixel Constant.
   */
  private static final int WINDOW_WIDTH = 400;

  /**
   * {@code Window} Height (y) Pixel Constant.
   */
  private static final int WINDOW_HEIGHT = 300;

  /**
   * {@code Border} class Empty Border parameter for outermost outlining around a JFrame.
   */
  private static final int OUTER_BORDER = 12;

  /**
   * {@code Border} class Empty Border parameter for innermost outlining around a JFrame.
   */
  private static final int INNER_BORDER = 6;

  //  4. Bottom Layout Constants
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
   * {@code FlowLayout} horizontal gap between elements.
   */
  private static final int X_GAP = 8;

  /**
   * {@code FLowLayout} vertical gap between elements.
   */
  private static final int Y_GAP = 0;

  private static final LayoutManager TOP_LAYOUT =
      new BorderLayout(
          BORDERLAYOUT_HORIZONTAL_GAP,
          BORDERLAYOUT_VERTICAL_GAP);

  private static final Border TOP_BORDER =
      BorderFactory.createEmptyBorder(
          OUTER_BORDER,
          OUTER_BORDER,
          INNER_BORDER,
          OUTER_BORDER);

  private static final Border CENTER_BORDER =
      BorderFactory.createEmptyBorder(
          INNER_BORDER,
          OUTER_BORDER,
          INNER_BORDER,
          OUTER_BORDER);

  private static final LayoutManager BOTTOM_LAYOUT =
      new BorderLayout(
          BORDERLAYOUT_HORIZONTAL_GAP,
          BORDERLAYOUT_VERTICAL_GAP);

  private static final Border BOTTOM_BORDER =
      BorderFactory.createEmptyBorder(
          INNER_BORDER,
          OUTER_BORDER,
          OUTER_BORDER,
          OUTER_BORDER);

  private static final LayoutManager BUTTON_LAYOUT =
      new FlowLayout(
          FlowLayout.CENTER,
          X_GAP,
          Y_GAP);

  // Constructors
  /**
   * The Primary Constructor for class {@code GameView}
   *
   * @param listener The {@code GameInterface} listener to forward user actions to.
   */
  public GameView(GameInterface listener) {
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

    // West Components;
    buildWestComps();

    // Center Components
    buildCenterComps();

    // East Components
    buildEastComps();

    // Bottom Components
    buildBottomComps();
  }

  private void buildTopComps() {
    // TODO: Auto-generated method stub
  }

  private void buildWestComps() {
    // TODO: Manually generated method stub
  }

  private void buildCenterComps() {
    // TODO: Auto-generated method stub

  }

  private void buildEastComps() {
    // TODO: Manually generated method stub
    // TODO: Build New Game Button
    // NOTE: New Game Button should have three options:
    // New Game (Same Settings); New Game (New Settings); Cancel
  }

  private void buildBottomComps() {
    // TODO: Auto-generated method stub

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
}
