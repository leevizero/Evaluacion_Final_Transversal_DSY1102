package cl.duoc.MSF.controlador;

import cl.duoc.MSF.model.Base;
import cl.duoc.MSF.model.Proveedor;
import cl.duoc.MSF.repository.BaseRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;

public class BaseController {
    @FXML private TextField textFieldBuscar;
    @FXML private Label labelMensaje;
    @FXML private Label labelCantidadBases;
    @FXML private TableView<Base> tableViewBases;
    @FXML private TableColumn<Base, String> tableColumnCodigo;
    @FXML private TableColumn<Base, String> tableColumnTipo;
    @FXML private TableColumn<Base, String> tableColumnNombreBase;
    @FXML private TableColumn<Base, Proveedor> tableColumnProveedor;
    @FXML private TableColumn<Base, Integer> tableColumnCantidadSoldados;
    @FXML private TableColumn<Base, Integer> tableColumnCantidadArmamento;
    @FXML private TableColumn<Base, LocalDate> tableColumnFechaConstruccion;
    @FXML private TableColumn<Base, String> tableColumnEstadoConstruccion;
    @FXML private TableColumn<Base, Integer> tableColumnPrecioBase;
    @FXML private TableColumn<Base, Double> tableColumnPrecioFinal;

    private final BaseRepository repository;
    private ObservableList<Base> listaBases;
    private FilteredList<Base> listaFiltrada;

    public BaseController() {
        this.repository = new BaseRepository();
    }

    @FXML
    public void initialize() {
        configurarColumnas();
        listaBases = FXCollections.observableArrayList();
        listaFiltrada = new FilteredList<>(listaBases, b -> true);

        textFieldBuscar.textProperty().addListener((obs, valorAnterior, valorNuevo) -> {
            listaFiltrada.setPredicate(base -> {
                if (valorNuevo == null || valorNuevo.isBlank()) {
                    return true;
                }
                String filtro = valorNuevo.toLowerCase().trim();
                boolean coincideCodigo = base.getCodigo().toLowerCase().contains(filtro);
                boolean coincideProveedor = base.getProveedor() != null && (
                        base.getProveedor().getNombreProveedor().toLowerCase().contains(filtro) ||
                                base.getProveedor().getRutEmpresa().toLowerCase().contains(filtro)
                );
                return coincideCodigo || coincideProveedor;
            });
            actualizarContador();
        });

        SortedList<Base> listaOrdenada = new SortedList<>(listaFiltrada);
        listaOrdenada.comparatorProperty().bind(tableViewBases.comparatorProperty());
        tableViewBases.setItems(listaOrdenada);

        cargarTabla();
    }

    private void configurarColumnas() {
        tableColumnCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        tableColumnTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        tableColumnNombreBase.setCellValueFactory(new PropertyValueFactory<>("nombreBase"));
        tableColumnProveedor.setCellValueFactory(new PropertyValueFactory<>("proveedor"));
        tableColumnCantidadSoldados.setCellValueFactory(new PropertyValueFactory<>("cantidadSoldados"));
        tableColumnCantidadArmamento.setCellValueFactory(new PropertyValueFactory<>("cantidadArmamento"));
        tableColumnFechaConstruccion.setCellValueFactory(new PropertyValueFactory<>("fechaConstruccion"));
        tableColumnEstadoConstruccion.setCellValueFactory(new PropertyValueFactory<>("estadoConstruccion"));
        tableColumnPrecioBase.setCellValueFactory(new PropertyValueFactory<>("precioBase"));
        tableColumnPrecioFinal.setCellValueFactory(new PropertyValueFactory<>("precioFinal"));
    }

    public void cargarTabla() {
        try {
            listaBases.setAll(repository.obtenerBases());
            actualizarContador();
            labelMensaje.setText("Datos sincronizados correctamente.");
        } catch (SQLException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", "No se pudieron cargar las bases: " + ex.getMessage());
        }
    }

    private void actualizarContador() {
        labelCantidadBases.setText(String.valueOf(listaFiltrada.size()));
    }

    @FXML
    protected void abrirFormularioNuevo() {
        abrirVentanaFormulario(null);
    }

    @FXML
    protected void abrirFormularioEditar() {
        Base seleccionada = tableViewBases.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione una base de la tabla para editar.");
            return;
        }
        abrirVentanaFormulario(seleccionada);
    }

    private void abrirVentanaFormulario(Base baseAEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/MSF/FormularioBase.fxml"));
            Parent root = loader.load();

            FormularioBaseController formController = loader.getController();
            formController.inicializarDatos(repository, baseAEditar);

            Stage stage = new Stage();
            stage.setTitle(baseAEditar == null ? "Registrar Nueva Base" : "Editar Base " + baseAEditar.getCodigo());
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            if (formController.isGuardadoExitoso()) {
                cargarTabla();
            }
        } catch (IOException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Interfaz", "No se pudo abrir el formulario: " + ex.getMessage());
        }
    }

    @FXML
    protected void eliminarBase() {
        Base seleccionada = tableViewBases.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione una base de la tabla para eliminar.");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Está seguro de eliminar la base " + seleccionada.getCodigo() + "?");
        confirmacion.setContentText("Base: " + seleccionada.getNombreBase() + "\nEsta acción no se puede deshacer.");

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            try {
                if (repository.eliminarBase(seleccionada.getCodigo())) {
                    labelMensaje.setText("Base " + seleccionada.getCodigo() + " eliminada.");
                    cargarTabla();
                } else {
                    mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo eliminar la base seleccionada.");
                }
            } catch (SQLException ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", ex.getMessage());
            }
        }
    }
    @FXML
    protected void abrirGestionProveedores() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/cl/duoc/MSF/Proveedores-view.fxml"));
            Parent root = loader.load();

            ProveedoresController provController = loader.getController();
            provController.inicializarDatos(repository);

            Stage stage = new Stage();
            stage.setTitle("MSF - Gestión de Proveedores");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            cargarTabla();
        } catch (Exception ex) {
            System.err.println(ex.getMessage());;
        } {
        }
    }

    @FXML
    protected void listarTodasBases() {
        textFieldBuscar.clear();
        cargarTabla();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String contenido) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(contenido);
        alerta.showAndWait();
    }
}