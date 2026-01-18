package com.app.controller;

import com.app.model.ICalculable;
import com.app.view.MainFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GradeController implements ActionListener {

    private final ICalculable model;
    private final MainFrame view;

    public GradeController(ICalculable model, MainFrame view) {
        this.model = model;
        this.view = view;
        this.view.getBtnCalcular().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        double promedio = model.calcularPromedio(
                view.getNota1(),
                view.getNota2(),
                view.getNota3()
        );
        view.setResultado(promedio);
    }
}
