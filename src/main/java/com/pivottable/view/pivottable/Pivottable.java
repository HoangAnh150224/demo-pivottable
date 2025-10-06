package com.pivottable.view.pivottable;


import com.pivottable.view.main.MainView;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.StandardView;
import io.jmix.flowui.view.ViewController;
import io.jmix.flowui.view.ViewDescriptor;

@Route(value = "pivottable", layout = MainView.class)
@ViewController(id = "Pivottable")
@ViewDescriptor(path = "pivottable.xml")
public class Pivottable extends StandardView {

}