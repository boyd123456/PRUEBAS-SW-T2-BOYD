package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.InventoryPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.SelectFromOptions;

public class SortProducts {

    public static Performable by(String sortOption) {

        return Task.where(
                "{0} sorts products by '" + sortOption + "'",

                SelectFromOptions.byVisibleText(sortOption)
                        .from(
                                Target.the("Product sort selector")
                                        .locatedBy(
                                                InventoryPage.ORDER_PRODUCT_SELECT
                                        )
                        )
        );
    }
}