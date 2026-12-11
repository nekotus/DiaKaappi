package com.example.views;

import com.example.data.Supply;
import com.example.data.SupplyRepository;
import com.example.data.SupplyDetails;
import com.example.data.SupplyDetailsRepository;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import jakarta.annotation.security.PermitAll;

// Lisätietojen näkymä
@Route(value = "supply-details", layout = MainLayout.class)
@PageTitle("Tarvikkeiden lisätiedot | DiaKaappi")
@PermitAll
public class SupplyDetailsView extends VerticalLayout {


    // Repot
    private final SupplyDetailsRepository supplyDetailsRepository;
    private final SupplyRepository supplyRepository;

    // Lisätiedot näkymä
    private final Grid<SupplyDetails> grid =
            new Grid<>(SupplyDetails.class, false);

    // Lomake
    private final ComboBox<Supply> supply =
            new ComboBox<>("Hoitotarvike");

    private final TextField productCode =
            new TextField("Tuotekoodi");

    private final IntegerField packageSize =
            new IntegerField("Pakkauskoko");

    private final TextField storageLocation =
            new TextField("Säilytyspaikka");

    private final TextField supplier =
            new TextField("Toimittaja");

    private final TextField description =
            new TextField("Lisätiedot");


    // Lomake painikkeet
    private final Button newButton = new Button("Uudet lisätiedot");
    private final Button saveButton = new Button("Tallenna");
    private final Button deleteButton = new Button("Poista");


    // Yhdistäminen ja lisätiedot
    private final BeanValidationBinder<SupplyDetails> binder =
            new BeanValidationBinder<>(SupplyDetails.class);

    private SupplyDetails selectedDetails;

    // Konstruktori
    public SupplyDetailsView(
            SupplyDetailsRepository supplyDetailsRepository,
            SupplyRepository supplyRepository
    ) {
        this.supplyDetailsRepository = supplyDetailsRepository;
        this.supplyRepository = supplyRepository;


    // Otsikko
    H1 title = new H1("Tarvikkeiden lisätiedot");

    // Taulukon sarakkeet
     grid.addColumn(details -> details.getSupply().getName())
            .setHeader("Hoitotarvike");

    grid.addColumn(SupplyDetails::getProductCode)
            .setHeader("Tuotekoodi");

    grid.addColumn(SupplyDetails::getPackageSize)
            .setHeader("Pakkauskoko");

    grid.addColumn(SupplyDetails::getStorageLocation)
            .setHeader("Säilytyspaikka");

    grid.addColumn(SupplyDetails::getSupplier)
            .setHeader("Toimittaja");

    grid.addColumn(SupplyDetails::getDescription)
            .setHeader("Lisätiedot");

    // Näkymä
    setSizeFull();
    grid.setSizeFull();

    // Haetaan tarvikkeet
    supply.setItems(supplyRepository.findAll());
    supply.setItemLabelGenerator(Supply::getName);

    // Luodaan lomake
    FormLayout form = new FormLayout();

    form.add(supply,productCode,packageSize,
    storageLocation,supplier,description);

    HorizontalLayout buttons = new HorizontalLayout(
            newButton, saveButton, deleteButton);

    // Yhdistetään ja lisätään lomakkeen osat
        binder.bindInstanceFields(this);

        // Lisätietojen lisääminen
        newButton.addClickListener(event -> newDetails());

        // Lisätietojen tallentaminen
        saveButton.addClickListener(event -> saveDetails());

        // Lisätietojen poistaminen
        deleteButton.addClickListener(event -> deleteDetails());

        // Valitaan haluttu lisätieto
        grid.asSingleSelect().addValueChangeListener(event -> {
            if (event.getValue() != null) {
                selectedDetails = event.getValue();
                binder.readBean(selectedDetails);

                deleteButton.setEnabled(true);

                supply.setEnabled(false);
            }
        });

    add(title, form, buttons, grid);

    // Tiedot tietokannasta ja alustetaan lomake
        refreshGrid();

        newDetails();
}

// Päivitetään sisältö
    private  void refreshGrid() {
        grid.setItems(supplyDetailsRepository.findAll());
    }

    // Lomakkeen tyhjennys
    private void newDetails() {
        grid.deselectAll();

        selectedDetails = new SupplyDetails();

        supply.setEnabled(true);
        binder.readBean(selectedDetails);

        deleteButton.setEnabled(false);
    }

    // Tallentaminen ja muokkaus
    private void saveDetails() {

        if (binder.writeBeanIfValid(selectedDetails)) {

            // Tarkistetaan 1:1 relaatio
            if (selectedDetails.getId() == null &&
                    supplyDetailsRepository.existsBySupply_Id(
                            selectedDetails.getSupply().getId())) {

                Notification.show("Hoitotarvikkeella on jo lisätiedot");
                return;
            }

            // Tallennetaan, päivitetään ja tyhjennetään lomake
            supplyDetailsRepository.save(selectedDetails);

            refreshGrid();
            newDetails();

            Notification.show("Lisätiedot tallennettu");

        } else {
            Notification.show("Tarkista lomakkeen tiedot");
        }
    }


    // Poistaminen
    private void deleteDetails() {
        if (selectedDetails != null && selectedDetails.getId() != null) {
            supplyDetailsRepository.delete(selectedDetails);
            refreshGrid();
            newDetails();

            Notification.show("Lisätiedot poistettu");
        }
        }


        }
