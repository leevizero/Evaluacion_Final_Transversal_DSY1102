package cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.controlador;

import cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.model.*;
import cl.duoc.evaluacion_final_transversal_dsy1102.evaluacion_final_transversal_dsy1102.repository.BaseRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.sql.SQLException;
import java.time.LocalDate;

public class BaseController {
    @FXML private VBox vboxCombate;
    @FXML private VBox vboxMedico;
    @FXML private VBox vboxAdministrativo;
    @FXML private VBox vboxInteligencia;
    @FXML private Label labelTitulo;
    @FXML private Label labelCodigo;
    @FXML private Label labelNombreBase;
    @FXML private Label labelCantidadSoldados;
    @FXML private Label labelFechaConstruccion;
    @FXML private Label labelCantidadArmamento;
    @FXML private Label labelPrecioBase;
    @FXML private Label labelEstadoConstruccion;
    @FXML private Label labelProveedor;
    @FXML private Label labelTipo;
    @FXML private Label labelAntiBalas;
    @FXML private Label labelCascos;
    @FXML private Label labelVisionNocturna;
    @FXML private Label labelMedicamentos;
    @FXML private Label labelCapacidadAtencion;
    @FXML private Label labelMaquinasOxigeno;
    @FXML private Label labelCapacidadComedor;
    @FXML private Label labelMaterialesConstruccion;
    @FXML private Label labelComputadores;
    @FXML private Label labelEspias;
    @FXML private Label labelRadios;
    @FXML private Label labelAntenas;
    @FXML private TextField textFieldCodigo;
    @FXML private TextField textFieldNombreBase;
    @FXML private TextField textFieldCantidadSoldados;
    @FXML private TextField textFieldFechaConstruccion;
    @FXML private TextField textFieldCantidadArmamento;
    @FXML private TextField textFieldPrecioBase;
    @FXML private ComboBox<String> comboBoxEstadoConstruccion;
    @FXML private ComboBox<Proveedor> comboBoxProveedor;
    @FXML private ComboBox<String> comboBoxTipo;
    @FXML private TextField textFieldAntiBalas;
    @FXML private TextField textFieldCascos;
    @FXML private TextField textFieldVisionNocturna;
    @FXML private TextField textFieldMedicamentos;
    @FXML private TextField textFieldCapacidadAtencion;
    @FXML private TextField textFieldMaquinasOxigeno;
    @FXML private TextField textFieldCapacidadComedor;
    @FXML private TextField textFieldMaterialesConstruccion;
    @FXML private TextField textFieldComputadores;
    @FXML private TextField textFieldEspias;
    @FXML private TextField textFieldRadios;
    @FXML private TextField textFieldAntenas;
    @FXML private Button buttonRegistrar;
    @FXML private Button buttonModificar;
    @FXML private Button buttonEliminar;
    @FXML private Button buttonLimpiar;
    @FXML private Button buttonBuscar;
    @FXML private Button buttonListar;
    @FXML private Label labelListadoBases;
    @FXML private Label labelBuscarCodigo;
    @FXML private Label labelMensaje;
    @FXML private Label labelTotalBases;
    @FXML private Label labelCantidadBases;
    @FXML private TextField textFieldBuscarCodigo;
    @FXML private TableView<Base> tableViewBases;
    @FXML private TableColumn<Base, String> tableColumnCodigo;
    @FXML private TableColumn<Base, String> tableColumnTipo;
    @FXML private TableColumn<Base, String> tableColumnNombreBase;
    @FXML private TableColumn<Base, Proveedor> tableColumnProveedor;
    @FXML private TableColumn<Base, Integer> tableColumnCantidadNucleos;
    @FXML private TableColumn<Base, Integer> tableColumnCantidadArmamento;
    @FXML private TableColumn<Base, LocalDate> tableColumnFechaConstruccion;
    @FXML private TableColumn<Base, String> tableColumnEstadoConstruccion;
    @FXML private TableColumn<Base, Integer> tableColumnPrecioBase;
    @FXML private TableColumn<Base, Double> tableColumnPrecioFinal;

    @FXML
    public void initialize() {
        comboBoxTipo.getItems().addAll("Combate", "Médica", "Administrativo", "Inteligencia");
        comboBoxEstadoConstruccion.getItems().addAll("Planos listos", "En construcción", "Base construida");
        vboxCombate.setDisable(true);
        vboxMedico.setDisable(true);
        vboxAdministrativo.setDisable(true);
        vboxInteligencia.setDisable(true);
        try {
            comboBoxProveedor.getItems().addAll(new BaseRepository().obtenerProveedores());
        } catch (SQLException ex) {
            mostrarMensaje(ex.getMessage());
        }
        comboBoxTipo.setOnAction(event -> {
            String tipo = comboBoxTipo.getValue();
            vboxCombate.setDisable(true);
            vboxMedico.setDisable(true);
            vboxAdministrativo.setDisable(true);
            vboxInteligencia.setDisable(true);
            textFieldAntiBalas.clear();
            textFieldCascos.clear();
            textFieldVisionNocturna.clear();
            textFieldMedicamentos.clear();
            textFieldCapacidadAtencion.clear();
            textFieldMaquinasOxigeno.clear();
            textFieldCapacidadComedor.clear();
            textFieldMaterialesConstruccion.clear();
            textFieldComputadores.clear();
            textFieldEspias.clear();
            textFieldRadios.clear();
            textFieldAntenas.clear();

            if ("Combate".equals(tipo)) {
                vboxCombate.setDisable(false);
            } else if ("Médica".equals(tipo)) {
                vboxMedico.setDisable(false);
            } else if ("Administrativo".equals(tipo)) {
                vboxAdministrativo.setDisable(false);
            } else if ("Inteligencia".equals(tipo)) {
                vboxInteligencia.setDisable(false);
            }
        });

        tableViewBases.getSelectionModel().selectedItemProperty().addListener((listaObservable, seleccionAntigua, nuevaSeleccion) -> {
            if (nuevaSeleccion != null) {
                textFieldCodigo.setText(nuevaSeleccion.getCodigo());
                textFieldNombreBase.setText(nuevaSeleccion.getNombreBase());
                textFieldCantidadSoldados.setText(String.valueOf(nuevaSeleccion.getCantidadNucleos()));
                textFieldFechaConstruccion.setText(String.valueOf(nuevaSeleccion.getFechaConstruccion()));
                textFieldCantidadArmamento.setText(String.valueOf(nuevaSeleccion.getCantidadArmamento()));
                textFieldPrecioBase.setText(String.valueOf(nuevaSeleccion.getPrecioBase()));
                comboBoxEstadoConstruccion.setValue(nuevaSeleccion.getEstadoConstruccion());
                comboBoxProveedor.setValue(nuevaSeleccion.getProveedor());

                if (nuevaSeleccion instanceof BaseCombate bc) {
                    comboBoxTipo.setValue("Combate");
                    textFieldAntiBalas.setText(String.valueOf(bc.getCantidadAntiBalas()));
                    textFieldCascos.setText(String.valueOf(bc.getCantidadCascos()));
                    textFieldVisionNocturna.setText(String.valueOf(bc.getCantidadVisionNocturna()));
                } else if (nuevaSeleccion instanceof BaseMedico bm) {
                    comboBoxTipo.setValue("Médica");
                    textFieldMedicamentos.setText(String.valueOf(bm.getCantidadMedicamentos()));
                    textFieldCapacidadAtencion.setText(String.valueOf(bm.getCapacidadAtencion()));
                    textFieldMaquinasOxigeno.setText(String.valueOf(bm.getCantidadMaquinasOxigeno()));
                } else if (nuevaSeleccion instanceof BaseAdministrativo ba) {
                    comboBoxTipo.setValue("Administrativo");
                    textFieldCapacidadComedor.setText(String.valueOf(ba.getCapacidadComedor()));
                    textFieldMaterialesConstruccion.setText(ba.getMaterialesConstruccion());
                } else if (nuevaSeleccion instanceof BaseInteligencia bi) {
                    comboBoxTipo.setValue("Inteligencia");
                    textFieldComputadores.setText(String.valueOf(bi.getCantidadComputadores()));
                    textFieldEspias.setText(String.valueOf(bi.getCantidadEspias()));
                    textFieldRadios.setText(String.valueOf(bi.getCantidadRadios()));
                    textFieldAntenas.setText(String.valueOf(bi.getCantidadAntenas()));
                }
            }
        });

        cargarTabla();
    }

    public void cargarTabla() {
        tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        tableColumnNombreBase.setCellValueFactory(new PropertyValueFactory<>("nombreBase"));
        tableColumnProveedor.setCellValueFactory(new PropertyValueFactory<>("proveedor"));
        tableColumnCantidadNucleos.setCellValueFactory(new PropertyValueFactory<>("cantidadNucleos"));
        tableColumnCantidadArmamento.setCellValueFactory(new PropertyValueFactory<>("cantidadArmamento"));
        tableColumnFechaConstruccion.setCellValueFactory(new PropertyValueFactory<>("fechaConstruccion"));
        tableColumnEstadoConstruccion.setCellValueFactory(new PropertyValueFactory<>("estadoConstruccion"));
        tableColumnPrecioBase.setCellValueFactory(new PropertyValueFactory<>("precioBase"));
        tableColumnPrecioFinal.setCellValueFactory(new PropertyValueFactory<>("precioFinal"));


        ObservableList<Base> data = null;
        try {
            data = FXCollections.observableArrayList(new BaseRepository().obtenerBases());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        tableViewBases.setItems(data);




        labelCantidadBases.setText(String.valueOf(data.size()));
    }

    public void limpiarFormulario() {
        textFieldCodigo.clear();
        textFieldNombreBase.clear();
        textFieldCantidadSoldados.clear();
        textFieldFechaConstruccion.clear();
        textFieldCantidadArmamento.clear();
        textFieldPrecioBase.clear();

        comboBoxEstadoConstruccion.getSelectionModel().clearSelection();
        comboBoxProveedor.getSelectionModel().clearSelection();
        comboBoxTipo.getSelectionModel().clearSelection();

        textFieldAntiBalas.clear();
        textFieldCascos.clear();
        textFieldVisionNocturna.clear();

        textFieldMedicamentos.clear();
        textFieldCapacidadAtencion.clear();
        textFieldMaquinasOxigeno.clear();

        textFieldCapacidadComedor.clear();
        textFieldMaterialesConstruccion.clear();

        textFieldComputadores.clear();
        textFieldEspias.clear();
        textFieldRadios.clear();
        textFieldAntenas.clear();

        textFieldBuscarCodigo.clear();

        tableViewBases.getSelectionModel().clearSelection();

        labelMensaje.setText("");

        textFieldCodigo.requestFocus();
    }

    public void mostrarMensaje(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setContentText(mensaje);
        alerta.show();
    }

    @FXML protected void registrarBase() {
        try {
            if (textFieldCodigo.getText().isBlank() || textFieldNombreBase.getText().isBlank() || textFieldCantidadSoldados.getText().isBlank() ||
                    textFieldFechaConstruccion.getText().isBlank() || textFieldCantidadArmamento.getText().isBlank() || textFieldPrecioBase.getText().isBlank() ||
                    comboBoxEstadoConstruccion.getValue() == null || comboBoxProveedor.getValue() == null || comboBoxTipo.getValue() == null) {
                labelMensaje.setText("Complete todos los campos obligatorios");
                return;
            }

            String codigo = textFieldCodigo.getText().trim();
            String nombreBase = textFieldNombreBase.getText().trim();
            int cantidadSoldados = Integer.parseInt(textFieldCantidadSoldados.getText().trim());
            LocalDate fechaConstruccion = LocalDate.parse(textFieldFechaConstruccion.getText().trim());
            int cantidadArmamento = Integer.parseInt(textFieldCantidadArmamento.getText().trim());
            int precioBase = Integer.parseInt(textFieldPrecioBase.getText().trim());
            String estadoConstruccion = comboBoxEstadoConstruccion.getValue();
            Proveedor proveedor = comboBoxProveedor.getValue();
            String tipo = comboBoxTipo.getValue();

            if (precioBase <= 0 || cantidadSoldados <= 0) {
                labelMensaje.setText("Los valores numéricos deben ser mayores a cero");
                return;
            }

            Base base;
            if (tipo.equals("Combate")) {
                if (textFieldAntiBalas.getText().isBlank() || textFieldCascos.getText().isBlank() || textFieldVisionNocturna.getText().isBlank()) {
                    labelMensaje.setText("Complete los datos de Combate");
                    return;
                }
                int antiBalas = Integer.parseInt(textFieldAntiBalas.getText().trim());
                int cascos = Integer.parseInt(textFieldCascos.getText().trim());
                int visionNocturna = Integer.parseInt(textFieldVisionNocturna.getText().trim());
                base = new BaseCombate(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor, antiBalas, cascos, visionNocturna);
            } else if (tipo.equals("Médica")) {
                if (textFieldMedicamentos.getText().isBlank() || textFieldCapacidadAtencion.getText().isBlank() || textFieldMaquinasOxigeno.getText().isBlank()) {
                    labelMensaje.setText("Complete los datos de Médica");
                    return;
                }
                int medicamentos = Integer.parseInt(textFieldMedicamentos.getText().trim());
                int capacidadAtencion = Integer.parseInt(textFieldCapacidadAtencion.getText().trim());
                int maquinasOxigeno = Integer.parseInt(textFieldMaquinasOxigeno.getText().trim());
                base = new BaseMedico(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor, medicamentos, capacidadAtencion, maquinasOxigeno);
            } else if (tipo.equals("Administrativo")) {
                if (textFieldCapacidadComedor.getText().isBlank() || textFieldMaterialesConstruccion.getText().isBlank()) {
                    labelMensaje.setText("Complete los datos de Administrativo");
                    return;
                }
                int capacidadComedor = Integer.parseInt(textFieldCapacidadComedor.getText().trim());
                String materiales = textFieldMaterialesConstruccion.getText().trim();
                base = new BaseAdministrativo(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor, capacidadComedor, materiales);
            } else if (tipo.equals("Inteligencia")) {
                if (textFieldComputadores.getText().isBlank() || textFieldEspias.getText().isBlank() || textFieldRadios.getText().isBlank() || textFieldAntenas.getText().isBlank()) {
                    labelMensaje.setText("Complete los datos de Inteligencia");
                    return;
                }
                int computadores = Integer.parseInt(textFieldComputadores.getText().trim());
                int espias = Integer.parseInt(textFieldEspias.getText().trim());
                int radios = Integer.parseInt(textFieldRadios.getText().trim());
                int antenas = Integer.parseInt(textFieldAntenas.getText().trim());
                base = new BaseInteligencia(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor, computadores, espias, radios, antenas);
            } else {
                labelMensaje.setText("Tipo de base no válido");
                return;
            }


            boolean resp = new BaseRepository().agregarBase(base);
            if (resp) {
                mostrarMensaje("BASE REGISTRADA");
                limpiarFormulario();
                cargarTabla();
            } else {
                mostrarMensaje("BASE NO REGISTRADA");
            }


        } catch (NumberFormatException e) {
            labelMensaje.setText("Ingrese valores numéricos válidos");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML protected void modificarBase() {
        try {
            String codigo = textFieldCodigo.getText().trim();
            String nombreBase = textFieldNombreBase.getText().trim();
            int cantidadSoldados = Integer.parseInt(textFieldCantidadSoldados.getText().trim());
            LocalDate fechaConstruccion = LocalDate.parse(textFieldFechaConstruccion.getText().trim());
            int cantidadArmamento = Integer.parseInt(textFieldCantidadArmamento.getText().trim());
            int precioBase = Integer.parseInt(textFieldPrecioBase.getText().trim());
            String estadoConstruccion = comboBoxEstadoConstruccion.getValue();
            Proveedor proveedor = comboBoxProveedor.getValue();
            String tipo = comboBoxTipo.getValue();

            if (codigo.isBlank()) {
                labelMensaje.setText("Código de base no válido");
                return;
            }
            if (precioBase <= 0 || cantidadSoldados <= 0) {
                labelMensaje.setText("Los valores numéricos deben ser mayores a cero");
                return;
            }

            Base base;
            if (tipo.equals("Combate")) {
                if (textFieldAntiBalas.getText().isBlank() || textFieldCascos.getText().isBlank() || textFieldVisionNocturna.getText().isBlank()) {
                    labelMensaje.setText("Complete los datos de Combate");
                    return;
                }
                int antiBalas = Integer.parseInt(textFieldAntiBalas.getText().trim());
                int cascos = Integer.parseInt(textFieldCascos.getText().trim());
                int visionNocturna = Integer.parseInt(textFieldVisionNocturna.getText().trim());
                base = new BaseCombate(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor, antiBalas, cascos, visionNocturna);
            } else if (tipo.equals("Médica")) {
                if (textFieldMedicamentos.getText().isBlank() || textFieldCapacidadAtencion.getText().isBlank() || textFieldMaquinasOxigeno.getText().isBlank()) {
                    labelMensaje.setText("Complete los datos de Médica");
                    return;
                }
                int medicamentos = Integer.parseInt(textFieldMedicamentos.getText().trim());
                int capacidadAtencion = Integer.parseInt(textFieldCapacidadAtencion.getText().trim());
                int maquinasOxigeno = Integer.parseInt(textFieldMaquinasOxigeno.getText().trim());
                base = new BaseMedico(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor, medicamentos, capacidadAtencion, maquinasOxigeno);
            } else if (tipo.equals("Administrativo")) {
                if (textFieldCapacidadComedor.getText().isBlank() || textFieldMaterialesConstruccion.getText().isBlank()) {
                    labelMensaje.setText("Complete los datos de Administrativo");
                    return;
                }
                int capacidadComedor = Integer.parseInt(textFieldCapacidadComedor.getText().trim());
                String materiales = textFieldMaterialesConstruccion.getText().trim();
                base = new BaseAdministrativo(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor, capacidadComedor, materiales);
            } else if (tipo.equals("Inteligencia")) {
                if (textFieldComputadores.getText().isBlank() || textFieldEspias.getText().isBlank() || textFieldRadios.getText().isBlank() || textFieldAntenas.getText().isBlank()) {
                    labelMensaje.setText("Complete los datos de Inteligencia");
                    return;
                }
                int computadores = Integer.parseInt(textFieldComputadores.getText().trim());
                int espias = Integer.parseInt(textFieldEspias.getText().trim());
                int radios = Integer.parseInt(textFieldRadios.getText().trim());
                int antenas = Integer.parseInt(textFieldAntenas.getText().trim());
                base = new BaseInteligencia(codigo, precioBase, nombreBase, estadoConstruccion, cantidadSoldados, cantidadArmamento, fechaConstruccion, proveedor, computadores, espias, radios, antenas);
            } else {
                labelMensaje.setText("Tipo de base no válido");
                return;
            }


            boolean resp = new BaseRepository().modificarBase(base);
            if (resp) {
                mostrarMensaje("BASE MODIFICADA");
                limpiarFormulario();
                cargarTabla();
            } else {
                mostrarMensaje("BASE NO MODIFICADA");
            }


        } catch (NumberFormatException e) {
            labelMensaje.setText("Ingrese valores numéricos válidos");
        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML protected void eliminarBase() {
        try {
            String codigo = tableViewBases.getSelectionModel().getSelectedItem().getCodigo();

            if (codigo == null || codigo.isBlank()) {
                labelMensaje.setText("Código de base no válido");
                mostrarMensaje("ERROR");
                return;
            }

            boolean resp = new BaseRepository().eliminarBase(codigo);
            if (resp) {
                mostrarMensaje("BASe ELIMINADA");
                limpiarFormulario();
                cargarTabla();
            } else {
                mostrarMensaje("BASE NO ELIMINADA");
            }


        } catch (Exception ex) {
            labelMensaje.setText(ex.getMessage());
        }
    }

    @FXML protected void buscarBase() throws SQLException {
        try {
            if (textFieldBuscarCodigo.getText().isBlank()) {
                labelMensaje.setText("Ingrese un código para buscar");
                return;
            }
            String codigo = textFieldBuscarCodigo.getText().trim();

            Base b = new BaseRepository().obtenerBase(codigo);

            textFieldCodigo.setText(b.getCodigo());
            textFieldNombreBase.setText(b.getNombreBase());
            textFieldCantidadSoldados.setText(String.valueOf(b.getCantidadNucleos()));
            textFieldFechaConstruccion.setText(String.valueOf(b.getFechaConstruccion()));
            textFieldCantidadArmamento.setText(String.valueOf(b.getCantidadArmamento()));
            textFieldPrecioBase.setText(String.valueOf(b.getPrecioBase()));
            comboBoxEstadoConstruccion.setValue(b.getEstadoConstruccion());
            comboBoxProveedor.setValue(b.getProveedor());

            if (b instanceof BaseCombate bc) {
                comboBoxTipo.setValue("Combate");
                textFieldAntiBalas.setText(String.valueOf(bc.getCantidadAntiBalas()));
                textFieldCascos.setText(String.valueOf(bc.getCantidadCascos()));
                textFieldVisionNocturna.setText(String.valueOf(bc.getCantidadVisionNocturna()));
            } else if (b instanceof BaseMedico bm) {
                comboBoxTipo.setValue("Médica");
                textFieldMedicamentos.setText(String.valueOf(bm.getCantidadMedicamentos()));
                textFieldCapacidadAtencion.setText(String.valueOf(bm.getCapacidadAtencion()));
                textFieldMaquinasOxigeno.setText(String.valueOf(bm.getCantidadMaquinasOxigeno()));
            } else if (b instanceof BaseAdministrativo ba) {
                comboBoxTipo.setValue("Administrativo");
                textFieldCapacidadComedor.setText(String.valueOf(ba.getCapacidadComedor()));
                textFieldMaterialesConstruccion.setText(ba.getMaterialesConstruccion());
            } else if (b instanceof BaseInteligencia bi) {
                comboBoxTipo.setValue("Inteligencia");
                textFieldComputadores.setText(String.valueOf(bi.getCantidadComputadores()));
                textFieldEspias.setText(String.valueOf(bi.getCantidadEspias()));
                textFieldRadios.setText(String.valueOf(bi.getCantidadRadios()));
                textFieldAntenas.setText(String.valueOf(bi.getCantidadAntenas()));
            }


        } catch (Exception ex) {
            mostrarMensaje(ex.getMessage());
        }
    }

    @FXML protected void listarTodasBases() {

        cargarTabla();

    }

    @FXML protected void limpiar() {

        limpiarFormulario();

    }
}