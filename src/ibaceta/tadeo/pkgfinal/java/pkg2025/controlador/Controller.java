package ibaceta.tadeo.pkgfinal.java.pkg2025.controlador;

import ibaceta.tadeo.pkgfinal.java.pkg2025.modelo.*;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class Controller {
    
    private GestorVehiculos gestor = new GestorVehiculos();
    
    private ObservableList<Vehiculo> listaVehiculos = FXCollections.observableArrayList();
    
    @FXML
    public void initialize(){
        cmbColor.getItems().addAll(ColorVehiculo.values());

        cmbTipo.getItems().addAll(
                "Auto",
                "Moto",
                "Camion"
        );
        
        cmbOrden.getItems().addAll(
            "Modelo",
            "Titular",
            "Kilometraje"
        );      
        
        cmbTipo.setOnAction(e -> actualizarCamposEspecificos());
        
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));

        colPatente.setCellValueFactory(new PropertyValueFactory<>("patente"));

        colTitular.setCellValueFactory(new PropertyValueFactory<>("titular"));

        colColor.setCellValueFactory(new PropertyValueFactory<>("color"));

        colKm.setCellValueFactory(new PropertyValueFactory<>("kilometraje"));
       
        colTipo.setCellValueFactory(celda ->
            new javafx.beans.property.SimpleStringProperty(celda.getValue().getClass().getSimpleName())
        );
        
        tablaVehiculos.setItems(listaVehiculos);
        
        tablaVehiculos.getSelectionModel()
            .selectedItemProperty()
            .addListener((obs, viejo, nuevo) -> {

                if (nuevo != null){
                    cargarVehiculo(nuevo);
                }
        });
    }
    
    
    //==========================================
    // TextFIeld
    //==========================================
    @FXML
    private TextField txtModelo;

    @FXML
    private TextField txtPatente;

    @FXML
    private TextField txtTitular;

    @FXML
    private TextField txtKm;
    
    @FXML
    private TextField txtDato1;
    
    @FXML
    private TextField txtDato2;

    @FXML
    private TextField txtFiltro;
    
    //==========================================
    // ComboBox
    //==========================================

    @FXML
    private ComboBox<ColorVehiculo> cmbColor;

    @FXML
    private ComboBox<String> cmbTipo;
    
    @FXML
    private ComboBox<String> cmbOrden;
    
    @FXML
    private ComboBox<String> cmbDato2;
    //==========================================
    // Labels
    //==========================================    
    
    @FXML
    private Label lblDato1;

    @FXML
    private Label lblDato2;
    
    //==========================================
    // Button
    //==========================================  
    
    @FXML
    private Button btnAgregar;

    @FXML
    private Button btnActualizar;

    @FXML
    private Button btnEliminar;

    @FXML
    private Button btnOrdenar;

    @FXML
    private Button btnFiltro;

    @FXML
    private Button btnGuardarJson;

    @FXML
    private Button btnCargarJson;

    @FXML
    private Button btnGuardarCsv;

    @FXML
    private Button btnCargarCsv;

    @FXML
    private Button btnExportarTxt;
    
    //==========================================
    // TableView
    //==========================================
    
    @FXML
    private TableView<Vehiculo> tablaVehiculos;
    
    //==========================================
    // Columnas
    //==========================================  

    @FXML
    private TableColumn<Vehiculo, String> colModelo;

    @FXML
    private TableColumn<Vehiculo, String> colPatente;

    @FXML
    private TableColumn<Vehiculo, String> colTitular;

    @FXML
    private TableColumn<Vehiculo, ColorVehiculo> colColor;

    @FXML
    private TableColumn<Vehiculo, Integer> colKm;

    @FXML
    private TableColumn<Vehiculo, String> colTipo;
    
    //=========================================
    // Metodos CRUD
    //=========================================
    
    private void cargarVehiculo(Vehiculo v){
        txtModelo.setText(v.getModelo());

        txtPatente.setText(v.getPatente());

        txtTitular.setText(v.getTitular());

        txtKm.setText(String.valueOf(v.getKilometraje()));

        cmbColor.setValue(v.getColor());
        
        // Hace aparecer el botón de actualizar únicamente cuando hay un objeto seleccionado
        btnActualizar.setVisible(true);
        btnActualizar.setManaged(true);
        
        if (v instanceof Auto auto) {
            
            cmbTipo.setValue("Auto");
            actualizarCamposEspecificos();
            lblDato1.setText("Puertas");
            lblDato2.setText("Tipo Auto");
            txtDato1.setText(String.valueOf(auto.getPuertas()));
            cmbDato2.setValue(auto.getCategoria().name());
        }
        else if (v instanceof Moto moto) {

            cmbTipo.setValue("Moto");
            actualizarCamposEspecificos();
            lblDato1.setText("Cilindrada");
            lblDato2.setText("Tipo Moto");
            txtDato1.setText(String.valueOf(moto.getCilindrada()));
            cmbDato2.setValue(moto.getCategoria().name());
        }
        else if (v instanceof Camion camion) {

            cmbTipo.setValue("Camion");
            actualizarCamposEspecificos();
            lblDato1.setText("Altura");
            lblDato2.setText("Carga Máxima");
            txtDato1.setText(String.valueOf(camion.getAltura()));
            txtDato2.setText(String.valueOf(camion.getCargaMaxima()));
        }
    }
    
    private void actualizarCamposEspecificos() {

        String tipo = cmbTipo.getValue();

        if (tipo == null) {
            return;
        }

        switch (tipo) {
            case "Auto":

                lblDato1.setText("Puertas");
                lblDato2.setText("Tipo");

                txtDato2.setVisible(false);
                txtDato2.setManaged(false);

                cmbDato2.setVisible(true);
                cmbDato2.setManaged(true);
                
                cmbDato2.getItems().clear();

                for(TipoAuto t : TipoAuto.values()){
                    cmbDato2.getItems().add(t.name());
                }

                break;
            case "Moto":

                lblDato1.setText("Cilindrada");
                lblDato2.setText("Tipo");

                txtDato2.setVisible(false);
                txtDato2.setManaged(false);

                cmbDato2.setVisible(true);
                cmbDato2.setManaged(true);

                cmbDato2.getItems().clear();
                
                for(TipoMoto t : TipoMoto.values()){
                    cmbDato2.getItems().add(t.name());
                }

                break;
            case "Camion":

                lblDato1.setText("Altura");
                lblDato2.setText("Carga");

                cmbDato2.setVisible(false);
                cmbDato2.setManaged(false);

                txtDato2.setVisible(true);
                txtDato2.setManaged(true);

                break;
        }
    }
    
    @FXML
    private void agregarVehiculo(){
        String modelo = txtModelo.getText();
        String patente = txtPatente.getText();
        String titular = txtTitular.getText();

        int km = Integer.parseInt(txtKm.getText());

        ColorVehiculo color = cmbColor.getValue();

        String tipo = cmbTipo.getValue();
        
        Vehiculo vehiculo;
        
        if (modelo.isBlank() || patente.isBlank() || titular.isBlank() || tipo == null || color == null)
            return;

        switch (tipo) {
            case "Auto":
                int puertas = Integer.parseInt(txtDato1.getText());
                TipoAuto categoria = TipoAuto.valueOf(cmbDato2.getValue());

                vehiculo = new Auto(modelo, patente, color, titular, km, puertas, categoria);
                break;

            case "Moto":
                int cilindrada = Integer.parseInt(txtDato1.getText());
                TipoMoto tipoMoto = TipoMoto.valueOf(cmbDato2.getValue());

                vehiculo = new Moto(modelo, patente, color, titular, km, cilindrada, tipoMoto);
                break;

            case "Camion":
                double altura = Double.parseDouble(txtDato1.getText());
                double carga = Double.parseDouble(txtDato2.getText());
                
                vehiculo = new Camion(modelo, patente, color, titular, km, altura, carga);
                break;

            default:
                return;
        }

        if (gestor.agregar(vehiculo)) {
            listaVehiculos.add(vehiculo);
        }

        limpiarFormulario();
    }
    
    @FXML
    private void actualizarVehiculo(){
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            return;
        }

        String modelo = txtModelo.getText();
        String patente = txtPatente.getText();
        String titular = txtTitular.getText();
        int km = Integer.parseInt(txtKm.getText());
        ColorVehiculo color = cmbColor.getValue();
        String tipo = cmbTipo.getValue();
        
        Vehiculo nuevo;

        switch (tipo) {
            case "Auto":

                int puertas = Integer.parseInt(txtDato1.getText());
                TipoAuto categoria = TipoAuto.valueOf(cmbDato2.getValue());
                
                nuevo = new Auto(modelo, patente, color, titular, km, puertas, categoria);
                
                break;
            case "Moto":

                int cilindrada = Integer.parseInt(txtDato1.getText());
                TipoMoto tipoMoto = TipoMoto.valueOf(cmbDato2.getValue());

                nuevo = new Moto(modelo, patente, color, titular, km, cilindrada, tipoMoto);

                break;
            case "Camion":

                double altura = Double.parseDouble(txtDato1.getText());

                double carga = Double.parseDouble(txtDato2.getText());

                nuevo = new Camion(modelo, patente, color, titular, km, altura, carga);

                break;
            default:
                return;
        }

        if (gestor.actualizar(seleccionado, nuevo)) {
            
            int indice = listaVehiculos.indexOf(seleccionado);
            listaVehiculos.set(indice, nuevo);
        }

        tablaVehiculos.refresh();
        
        btnActualizar.setVisible(false);
        btnActualizar.setManaged(false);
        
        limpiarFormulario();
    }
    
    @FXML
    private void eliminarVehiculo(){
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();

        if (seleccionado == null)
            return;

        gestor.eliminar(seleccionado);
        listaVehiculos.remove(seleccionado);
        
        limpiarFormulario();
    }
    
    private void limpiarFormulario(){
        txtModelo.clear();
        txtPatente.clear();
        txtTitular.clear();
        txtKm.clear();
        txtDato1.clear();
        
        txtDato2.clear();
        cmbDato2.getSelectionModel().clearSelection();
        
        cmbColor.getSelectionModel().clearSelection();
        cmbTipo.getSelectionModel().clearSelection();
        
        txtFiltro.clear();
    }
    
    //=========================================
    // Metodos Filtrado y Ordenado
    //=========================================
    
    @FXML
    private void ordenarVehiculos() {
        String opcion = cmbOrden.getValue();

        if (opcion == null)
            return;

        switch (opcion) {

            case "Modelo":
                gestor.ordenarPorModelo();
                break;

            case "Titular":
                gestor.ordenarPorTitular();
                break;

            case "Kilometraje":
                gestor.ordenarPorKm();
                break;
        }
        listaVehiculos.setAll(gestor.obtenerTodos());
    }

    @FXML
    private void filtrarVehiculos(){
        String texto = txtFiltro.getText();

        if(texto.isBlank()){
            listaVehiculos.setAll(gestor.obtenerTodos());
            return;
        }

        listaVehiculos.setAll(gestor.filtrar(v -> 
                v.getModelo().toLowerCase().contains(texto.toLowerCase()) ||
                v.getTitular().toLowerCase().contains(texto.toLowerCase()) ||
                v.getPatente().toLowerCase().contains(texto.toLowerCase()))
        );
    }
    
    //=========================================
    // Metodos Persistencia de Datos
    //=========================================
    
    @FXML
    private void guardarJSON() {
        gestor.serializarJSON("vehiculos.json", gestor.obtenerTodos());
    }
    
    @FXML
    private void cargarJSON() {
        gestor = new GestorVehiculos();

        List<Vehiculo> lista = gestor.deserializarJSON("vehiculos.json");
        
        for (Vehiculo v : lista) {
            gestor.agregar(v);
        }
        
        listaVehiculos.setAll(lista);
    }    

    @FXML
    private void guardarCSV(){
        gestor.serializarCSV(
                "vehiculos.csv",
                gestor.obtenerTodos()
        );
    }
    
    @FXML
    private void cargarCSV() {
        gestor = new GestorVehiculos();

        List<Vehiculo> lista = gestor.deserializarCSV("vehiculos.csv");

        for (Vehiculo v : lista) {
            gestor.agregar(v);
        }

        listaVehiculos.setAll(lista);
    }
    
    @FXML
    private void exportarTXT(){
        gestor.exportarTXT(
                "reporteVehiculos.txt",
                listaVehiculos                                
        );
        //ObservableList ya rabaja con elementos tipo List entonces no hace falta convertir nada
    }
}
