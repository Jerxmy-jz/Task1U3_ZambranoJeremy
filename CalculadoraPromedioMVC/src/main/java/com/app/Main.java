package com.app;

import com.app.controller.GradeController;
import com.app.model.GradeManager;
import com.app.view.MainFrame;

public class Main {
    public static void main(String[] args) {
        GradeManager model = new GradeManager();
        MainFrame view = new MainFrame();
        new GradeController(model, view);
        view.setVisible(true);
    }
}
