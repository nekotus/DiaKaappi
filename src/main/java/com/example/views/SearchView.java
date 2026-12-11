package com.example.views;

import com.example.data.Supply;
import com.example.data.SupplySearchRepository;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.notification.Notification;

import com.example.data.Category;
import com.example.data.CategoryRepository;
import com.vaadin.flow.component.combobox.ComboBox;

import com.vaadin.flow.theme.lumo.LumoUtility;
import jakarta.annotation.security.RolesAllowed;


// Tarvikkeiden hakunäkymä
@Route(value = "search", layout = MainLayout.class)
@PageTitle("Haku | DiaKaappi")
@RolesAllowed({"SUPER", "USER"})
public class SearchView extends VerticalLayout {

    // Repo hakuja varten
    private final SupplySearchRepository supplySearchRepository;

    // Repo kategorioiden hakemiseen
    private final CategoryRepository categoryRepository;

// Hakujen näyttäminen
    private final Grid<Supply> grid =
            new Grid<>(Supply.class, false);

    // Hakukentät
    private final TextField name =
            new TextField("Hoitotarvikkeen nimi");

    private final TextField manufacturer =
            new TextField("Valmistaja");

    private final IntegerField quantity =
            new IntegerField("Määrä vähintään");

    // Päivämäärän kentät
    private final DatePicker startDate =
            new DatePicker("Tilauspäivä alkaen");

    private final DatePicker endDate =
            new DatePicker("Tilauspäivä asti");

    // Kategorian valitseminen
    private final ComboBox<Category> category =
            new ComboBox<>("Kategoria");

    // Haku kategorian perusteella
    private final TextField categoryName =
            new TextField("Kategorian nimi");


    // Haku OR hakua varten
    private final TextField keyword =
            new TextField("Hoitotarvike tai valmistaja");


    // Hakupainikkeet
    private final Button searchButton = new Button("Hae");

    private final Button clearButton =
            new Button("Tyhjennä hakuehdot");

    // Konstruktori
    public SearchView(SupplySearchRepository supplySearchRepository, CategoryRepository categoryRepository) {

        this.supplySearchRepository = supplySearchRepository;
        this.categoryRepository = categoryRepository;

        // Otsikko ja ohjeet
        H1 title = new H1("Hoitotarvikkeiden haku");

        Paragraph instructions = new Paragraph(
                "Hae hoitotarvikkeita haluamillasi hakuehdoilla.");

        //Ohjetekstin Lumo Utility tyylit
        instructions.addClassNames(
                LumoUtility.TextColor.SECONDARY,
                LumoUtility.FontSize.SMALL
        );

        // Sarakkeet
        grid.addColumn(Supply::getName)
                .setHeader("Hoitotarvike");

        grid.addColumn(Supply::getManufacturer)
                .setHeader("Valmistaja");

        grid.addColumn(supply -> supply.getCategory() != null
                        ? supply.getCategory().getName()
                        : "Ei kategoriaa")
                .setHeader("Kategoria");

        grid.addColumn(Supply::getQuantity)
                .setHeader("Määrä");

        grid.addColumn(Supply::getMinimumQuantity)
                .setHeader("Vähimmäismäärä");

        grid.addColumn(Supply::getOrderDate)
                .setHeader("Tilauspäivä");

        grid.addColumn(Supply::getReceivedDate)
                .setHeader("Saapumispäivä");

        grid.addColumn(Supply::getExpirationDate)
                .setHeader("Viimeinen käyttöpäivä");

        // Näkymä
        setSizeFull();
        grid.setSizeFull();

        // Kategoriahaku
        category.setItems(categoryRepository.findAll());
        category.setItemLabelGenerator(Category::getName);
        category.setClearButtonVisible(true);


        // lomake ja asettelu
        FormLayout form = new FormLayout();
        form.add(name, manufacturer, quantity, startDate, endDate, category, categoryName, keyword);

        // hakukentät
        form.setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1));


        HorizontalLayout buttons = new HorizontalLayout(
                searchButton, clearButton);

        // TOiminnallisuudet
        searchButton.addClickListener(event -> searchSupplies());
        clearButton.addClickListener(event -> clearSearch());


        //hakukentät
        VerticalLayout filters = new VerticalLayout();
        filters.add(form, buttons);
        filters.setWidth("340px");
        filters.getStyle().set("flex-shrink", "0");

        // Hakuehtojen Lumo Utility tyylit
        filters.addClassNames(
                LumoUtility.Background.BASE,
                LumoUtility.Padding.MEDIUM,
                LumoUtility.BorderRadius.LARGE,
                LumoUtility.BoxShadow.SMALL
        );


        VerticalLayout results = new VerticalLayout();

        results.setPadding(false);
        results.add(grid);

        HorizontalLayout content = new HorizontalLayout();
        content.setSizeFull();
        content.add(filters, results);
        content.expand(results);
        add(title, instructions, content);
        expand(content);
        searchSupplies();

    }

    // Haetaan tarvikkeet annetuilal ehdoilla
    private void searchSupplies() {

        // Tarkistetaan päivämäärät
        if (startDate.getValue() != null
                && endDate.getValue() != null
                && startDate.getValue().isAfter(endDate.getValue())) {

            Notification.show("Alkupäivämäärä ei voi olla loppupäivämäärän jälkeen");
            return;
        }

        grid.setItems(supplySearchRepository.search(
                name.getValue(),
                manufacturer.getValue(),
                quantity.getValue(),
                startDate.getValue(),
                endDate.getValue(),
                category.getValue() != null ? category.getValue().getId() : null,
                categoryName.getValue(),
                keyword.getValue()
        ));
    }

    // Tyhjennetään
    private void clearSearch() {
        name.clear();
        manufacturer.clear();
        quantity.clear();
        startDate.clear();
        endDate.clear();
        category.clear();
        categoryName.clear();
        keyword.clear();

        // Haetaan kaikki tarvikkeet uudelleen
        searchSupplies();
    }

    }
