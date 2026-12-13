package cl.duoc.MSF.controlador;

import cl.duoc.MSF.model.Proveedor;
import cl.duoc.MSF.repository.BaseRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.Optional;

public class ProveedoresController {
    @FXML private TextField textFieldRut;
    @FXML private TextField textFieldNombre;
    @FXML private TextField textFieldCorreo;
    @FXML private TextField textFieldTelefono;
    @FXML private TextField textFieldRubro;
    @FXML private TextField textFieldBuscar;
    @FXML private Label labelMensajeForm;
    @FXML private Label labelCantidadProveedores;
    @FXML private TableView<Proveedor> tableViewProveedores;
    @FXML private TableColumn<Proveedor, String> tableColumnRut;
    @FXML private TableColumn<Proveedor, String> tableColumnNombre;
    @FXML private TableColumn<Proveedor, String> tableColumnCorreo;
    @FXML private TableColumn<Proveedor, String> tableColumnTelefono;
    @FXML private TableColumn<Proveedor, String> tableColumnRubro;

    private BaseRepository repository;
    private ObservableList<Proveedor> listaProveedores;
    private FilteredList<Proveedor> listaFiltrada;

    @FXML
    public void initialize() {
        tableColumnRut.setCellValueFactory(new PropertyValueFactory<>("rutEmpresa"));
        tableColumnNombre.setCellValueFactory(new PropertyValueFactory<>("nombreProveedor"));
        tableColumnCorreo.setCellValueFactory(new PropertyValueFactory<>("correoProveedor"));
        tableColumnTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        tableColumnRubro.setCellValueFactory(new PropertyValueFactory<>("rubro"));

        listaProveedores = FXCollections.observableArrayList();
        listaFiltrada = new FilteredList<>(listaProveedores, p -> true);

        textFieldBuscar.textProperty().addListener((obs, oldVal, newVal) -> {
            listaFiltrada.setPredicate(p -> {
                if (newVal == null || newVal.isBlank()) return true;
                String filtro = newVal.toLowerCase().trim();
                return p.getRutEmpresa().toLowerCase().contains(filtro) ||
                        p.getNombreProveedor().toLowerCase().contains(filtro) ||
                        p.getRubro().toLowerCase().contains(filtro);
            });
            labelCantidadProveedores.setText(String.valueOf(listaFiltrada.size()));
        });

        SortedList<Proveedor> listaOrdenada = new SortedList<>(listaFiltrada);
        listaOrdenada.comparatorProperty().bind(tableViewProveedores.comparatorProperty());
        tableViewProveedores.setItems(listaOrdenada);

        tableViewProveedores.getSelectionModel().selectedItemProperty().addListener((obs, ant, sel) -> {
            if (sel != null) {
                textFieldRut.setText(sel.getRutEmpresa());
                textFieldRut.setDisable(true);
                textFieldNombre.setText(sel.getNombreProveedor());
                textFieldCorreo.setText(sel.getCorreoProveedor());
                textFieldTelefono.setText(sel.getTelefono());
                textFieldRubro.setText(sel.getRubro());
                labelMensajeForm.setText("");
            }
        });
    }

    public void inicializarDatos(BaseRepository repository) {
        this.repository = repository;
        cargarTabla();
    }

    private void cargarTabla() {
        try {
            listaProveedores.setAll(repository.obtenerProveedores());
            labelCantidadProveedores.setText(String.valueOf(listaFiltrada.size()));
        } catch (SQLException ex) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", ex.getMessage());
        }
    }

    @FXML
    protected void registrarProveedor() {
        Proveedor p = validarYConstruirProveedor();
        if (p == null) return;

        try {
            if (repository.agregarProveedor(p)) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Proveedor registrado correctamente.");
                limpiarFormulario();
                cargarTabla();
            }
        } catch (SQLException ex) {
            labelMensajeForm.setText("Error al registrar (verifique que el RUT no exista): " + ex.getMessage());
        }
    }

    @FXML
    protected void modificarProveedor() {
        if (tableViewProveedores.getSelectionModel().getSelectedItem() == null) {
            labelMensajeForm.setText("Seleccione un proveedor de la tabla para modificar.");
            return;
        }
        Proveedor p = validarYConstruirProveedor();
        if (p == null) return;

        try {
            if (repository.modificarProveedor(p)) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Proveedor modificado correctamente.");
                limpiarFormulario();
                cargarTabla();
            }
        } catch (SQLException ex) {
            labelMensajeForm.setText("Error al modificar proveedor: " + ex.getMessage());
        }
    }

    @FXML
    protected void eliminarProveedor() {
        Proveedor seleccionado = tableViewProveedores.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            labelMensajeForm.setText("Seleccione un proveedor de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar proveedor " + seleccionado.getNombreProveedor() + "?");
        confirmacion.setContentText("RUT: " + seleccionado.getRutEmpresa());

        Optional<ButtonType> res = confirmacion.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            try {
                if (repository.eliminarProveedor(seleccionado.getRutEmpresa())) {
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Proveedor eliminado correctamente.");
                    limpiarFormulario();
                    cargarTabla();
                }
            } catch (SQLException ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "No se pudo eliminar", ex.getMessage());
            }
        }
    }

    @FXML
    protected void limpiarFormulario() {
        textFieldRut.clear();
        textFieldRut.setDisable(false);
        textFieldNombre.clear();
        textFieldCorreo.clear();
        textFieldTelefono.clear();
        textFieldRubro.clear();
        labelMensajeForm.setText("");
        tableViewProveedores.getSelectionModel().clearSelection();
    }

    @FXML
    protected void cerrarVentana() {
        Stage stage = (Stage) textFieldRut.getScene().getWindow();
        stage.close();
    }

    private Proveedor validarYConstruirProveedor() {
        String rut = textFieldRut.getText().trim().toUpperCase();
        String nombre = textFieldNombre.getText().trim();
        String correo = textFieldCorreo.getText().trim();
        String telefono = textFieldTelefono.getText().trim();
        String rubro = textFieldRubro.getText().trim();

        if (rut.isBlank() || nombre.isBlank() || correo.isBlank() || telefono.isBlank() || rubro.isBlank()) {
            labelMensajeForm.setText("Complete todos los campos del proveedor.");
            return null;
        }
        if (!rut.matches("^\\d{7,8}[0-9K]$")) {
            labelMensajeForm.setText("RUT inválido: ingrese 8 o 9 caracteres sin puntos ni guion (ej. 76123451K).");
            return null;
        }
        if (!correo.matches("^.+@.+\\..+$")) {
            labelMensajeForm.setText("Correo electrónico no válido.");
            return null;
        }
        if (!telefono.matches("^\\d{9}$")) {
            labelMensajeForm.setText("El teléfono debe tener exactamente 9 dígitos.");
            return null;
        }
        return new Proveedor(rut, nombre, correo, telefono, rubro);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String contenido) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(contenido);
        alerta.showAndWait();
    }
}