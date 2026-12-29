package org.vaadin.tatu;

import org.jspecify.annotations.NullMarked;

import com.vaadin.flow.dom.DomEventFilter;
import com.vaadin.flow.js.JsDefinition;
import com.vaadin.flow.js.JsExpression;
import com.vaadin.flow.js.JsSnippets;

@JsDefinition
@NullMarked
interface BeanTableEventsJs extends JsSnippets {

    @JsExpression("return event.detail == 1;")
    DomEventFilter singleClick();

    @JsExpression("return [32, 33, 34].includes(event.keyCode);")
    DomEventFilter selectionOrPagingKey();
}
