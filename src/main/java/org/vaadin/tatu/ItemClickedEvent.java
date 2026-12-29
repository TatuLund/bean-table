package org.vaadin.tatu;

import org.jspecify.annotations.NullMarked;

import com.vaadin.flow.component.ComponentEvent;

@SuppressWarnings({ "serial", "rawtypes" })
@NullMarked
public class ItemClickedEvent<R, C extends BeanTable>
        extends ComponentEvent<C> {
    private R item;

    public ItemClickedEvent(C source, R item,
            boolean fromClient) {
        super(source, fromClient);
        this.item = item;
    }

    public R getItem() {
        return item;
    }
}