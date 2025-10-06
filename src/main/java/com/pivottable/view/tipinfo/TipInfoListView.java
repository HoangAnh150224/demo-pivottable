package com.pivottable.view.tipinfo;

import com.pivottable.entity.TipInfo;

import com.pivottable.view.main.MainView;

import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "tip-infoes", layout = MainView.class)
@ViewController(id = "pivottable_TipInfo.list")
@ViewDescriptor(path = "tip-info-list-view1.xml")
@LookupComponent("tipInfoesDataGrid")
@DialogMode(width = "64em")
public class TipInfoListView extends StandardListView<TipInfo> {
}