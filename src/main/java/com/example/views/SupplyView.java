package com.example.views;

import com.example.data.Supply;
import com.example.data.SupplyRepository;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.data.binder.BeanValidationBinder;

import com.example.data.SupplyDetailsRepository;

import com.example.data.Category;
import com.example.data.CategoryRepository;
import com.vaadin.flow.component.combobox.ComboBox;

import jakarta.annotation.security.PermitAll;

import com.vaadin.flow.component.button.ButtonVariant;

//Hoitotarvikkeiden listausnäkymä
@Route(value = "supplies", layout = MainLayout.class)
@PageTitle("Hoitotarvikkeet | DiaKaappi")
@PermitAll
public class SupplyView extends VerticalLayout {

    // Repo tietokannan käsittelyä varten
    private final SupplyRepository supplyRepository;

    // Lisätietojen tarkistus
    private final SupplyDetailsRepository supplyDetailsRepository;

    // Kategorian hakeminen
    private final CategoryRepository categoryRepository;

    // Hoitotarvikkeiden näyttäminen
    private final Grid<Supply> grid = new Grid<>(Supply.class, false);

    // Lomake
    private final TextField name = new TextField("Hoitotarvike");
    private final TextField manufacturer = new TextField("Valmistaja");
    private final ComboBox<Category> category = new ComboBox<>("Kategoria");
    private final IntegerField quantity = new IntegerField("Määrä");
    private final IntegerField minimumQuantity = new IntegerField("Vähimmäismäärä");
    private final DatePicker orderDate = new DatePicker("Tilauspäivä");
    private final DatePicker receivedDate = new DatePicker("Saapumispäivä");
    private final DatePicker expirationDate = new DatePicker("Viimeinen käyttöpäivä");

    // Painikkeet lomakkeeseen
    private final Button saveButton = new Button("Tallenna");
    private final Button deleteButton = new Button("Poista");
    private final Button newButton = new Button("Uusi hoitotarvike");

    // Yhdistys ja nykyisen tarvikkeen näyttäminen
    private final BeanValidationBinder<Supply> binder =
            new BeanValidationBinder<>(Supply.class);

    private Supply selectedSupply;

    // Konstruktori
    public SupplyView(SupplyRepository supplyRepository, SupplyDetailsRepository supplyDetailsRepository, CategoryRepository categoryRepository) {
        this.supplyRepository = supplyRepository;
        this.supplyDetailsRepository = supplyDetailsRepository;
        this.categoryRepository = categoryRepository;

        //Otsikko
        H1 title = new H1("Hoitotarvikkeet");

        // SArakkeet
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

        // Koko
        setSizeFull();
        grid.setSizeFull();

// Haetaan kategoriat
        category.setItems(categoryRepository.findAll())
                .setIdentifierProvider(Category::getId);

        category.setItemLabelGenerator(Category::getName);

        category.setClearButtonVisible(true);

        // Lomake tietoja varten
        FormLayout form = new FormLayout();

        form.add(name, manufacturer, category, quantity, minimumQuantity,
                orderDate, receivedDate, expirationDate);


        //teema
        saveButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR);
        newButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);


        // Painikkeiden asettelui
        HorizontalLayout buttons = new HorizontalLayout(
                newButton, saveButton, deleteButton);

        // Yhdistetään supply entiteettiin
        binder.bindInstanceFields(this);

        // Uuden tarvikkeen lisääminen
        newButton.addClickListener(event -> newSupply());

        // Tarvikkeen tallentaminen
        saveButton.addClickListener(event -> saveSupply());

        // Tarvikkeen poistamienne
        deleteButton.addClickListener(event -> deleteSupply());

        //Valitaan muokattava tarvike tauluksota
        grid.asSingleSelect().addValueChangeListener(event -> {
            if (event.getValue() != null) {
                selectedSupply = event.getValue();
                binder.readBean(selectedSupply);
                deleteButton.setEnabled(true);
            }
        });


        // Lisätään näkymään
        add(title, form, buttons, grid);

        // Haetaan tietokannasta
        refreshGrid();

        // Alustetaan lomake
        newSupply();

    }


    // Haetaan tiedot tietokannasta ja päivitetään
    private void refreshGrid() {
        grid.setItems(supplyRepository.findAll());
    }


    // Lomakkeen tyhjennys
    private void newSupply() {
        grid.deselectAll();
        selectedSupply = new Supply();
        binder.readBean(selectedSupply);
        deleteButton.setEnabled(false);
    }

    // Tallentaan uusi tai muokattu hoitotarvike
    private void saveSupply() {

        // Tarkistetaan lomakkeen tiedot
        if (binder.writeBeanIfValid(selectedSupply)) {

            // Tallenetaan tietokantaan
            supplyRepository.save(selectedSupply);

            // Päivitetään taulukko ja tyhjennetään lomake
            refreshGrid();
            newSupply();

            Notification.show("Hoitotarvike tallennettu");

        } else {
            Notification.show("Tarkista lomakkeen tiedot");
        }
    }


    // Poistetaan hoitotarvike
    private void deleteSupply() {

        // Katsotaan onko tarvike olemassa
        if (selectedSupply != null && selectedSupply.getId() != null) {

            // Tarkistetaan onko lisätietoja
            if (supplyDetailsRepository.existsBySupply_Id(
                    selectedSupply.getId())) {

                Notification.show("Poista ensin hoitotarvikkeen lisätiedot");
                return;
            }

            //Poistetaan tietokannasta
            supplyRepository.delete(selectedSupply);

            // Päivitetään ja tyhjennetään lomake
            refreshGrid();
            newSupply();

            Notification.show("Hoitotarvike poistettu");
        }

        }


}