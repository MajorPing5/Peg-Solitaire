package controller;

import view.MainMenu;

/**
 *
 */
public class PrimeCtrlr implements MainMenuInterface {
  // Fields

  // -Layer Access-
  // --Views--
  private final MainMenu mainMenu;
  // --Models--
  // --Services

  /**
   * The Primary Constructor for class {@code PrimeCtrlr}
   */
  public PrimeCtrlr() {
    this.mainMenu = new MainMenu(this);
    this.mainMenu.setVisible(true);
  }

  @Override public void onStartButtonClick() {
    // Create next view by its controller
    new GameCtrlr();

    // Dispose current view
    this.mainMenu.dispose();
  }

  @Override public void onClearButtonClick() {
    // TODO Auto-generated method stub

  }
}
