/*
 * This source file is an example
 */
package org.helmo.mma.admin.views;

import org.helmo.mma.admin.presentations.view.View;

public class MainView implements View {
    public void afficherError(String message) {
        System.err.println(message);
    }
}
