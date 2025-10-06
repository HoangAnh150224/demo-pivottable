package com.pivottable.view.tipinfo;

import com.pivottable.entity.TipInfo;

import com.pivottable.view.main.MainView;

import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;

@Route(value = "tip-infoes/:id", layout = MainView.class)
@ViewController(id = "pivottable_TipInfo.detail")
@ViewDescriptor(path = "tip-info-detail-view1.xml")
@EditedEntityContainer("tipInfoDc")
public class TipInfoDetailView extends StandardDetailView<TipInfo> {
}