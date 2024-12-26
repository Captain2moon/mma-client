package org.helmo.mma.admin.presentations.menu;

import org.helmo.mma.admin.domains.exception.DataBaseException;

/**
 * Represents an action that can be executed from the menu.
 * <p>
 * This interface defines the contract for any action that can be performed
 * when selected from the menu. Each action must implement the {@code execute} method,
 * which contains the logic to be carried out when the action is triggered.
 * </p>
 */
public interface MenuAction {
    /**
     * Executes the specific action defined by the implementing class.
     * <p>
     * The {@code execute} method contains the logic that should be executed when
     * the action is selected from the menu, such as navigating to another screen
     * or performing some business logic.
     * </p>
     */
    void execute() throws DataBaseException;
}
