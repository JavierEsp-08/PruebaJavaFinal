package cl.duoc.goldenrichfinal.Controller;
import cl.duoc.goldenrichfinal.Model.Promocionable;
import cl.duoc.goldenrichfinal.Model.Vehiculo;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import cl.duoc.goldenrichfinal.Repository.VehiculoRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.Locale;
import java.util.Optional;


public class VehiculoController {
  package cl.duoc.goldenrichfinal.Controller;

        @FXML private TextField txtBuscar;
        @FXML private ComboBox<String> cmbFiltroTipo;
        @FXML private TableView<Vehiculo> tablaVehiculos;
        @FXML private TableColumn<Vehiculo, String> colCodigo;
        @FXML private TableColumn<Vehiculo, String> colTipo;
        @FXML private TableColumn<Vehiculo, String> colMarca;
        @FXML private TableColumn<Vehiculo, String> colModelo;
        @FXML private TableColumn<Vehiculo, String> colProveedor;
        @FXML private TableColumn<Vehiculo, LocalDate> colFecha;
        @FXML private TableColumn<Vehiculo, String> colEstado;
        @FXML private TableColumn<Vehiculo, String> colPrecioFinal;

        private final VehiculoRepository repository = new VehiculoRepository();
        private final ObservableList<Vehiculo> listaVehiculos = FXCollections.observableArrayList();
        private FilteredList<Vehiculo> listaFiltrada;
        private final NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(new Locale("es", "CL"));

        @FXML
        public void initialize() {
            cmbFiltroTipo.setItems(FXCollections.observableArrayList("Todos", "Automóvil", "SUV", "Camioneta"));
            cmbFiltroTipo.setValue("Todos");

            configurarColumnas();

            listaFiltrada = new FilteredList<>(listaVehiculos, p -> true);
            tablaVehiculos.setItems(listaFiltrada);

            txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
            cmbFiltroTipo.valueProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());

            cargarDatos();
        }

        private void configurarColumnas() {
            colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
            colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
            colMarca.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMarca()));
            colModelo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getModelo()));
            colProveedor.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDescripcionProveedor()));
            colFecha.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getFechaIngreso()));
            colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstadoComercial()));
            colPrecioFinal.setCellValueFactory(c -> new SimpleStringProperty(formatoMoneda.format(c.getValue().calcularPrecioFinal())));
        }

        public void cargarDatos() {
            try {
                listaVehiculos.setAll(repository.obtenerTodos());
                aplicarFiltros();
            } catch (SQLException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error de Conexión", e.getMessage());
            }
        }

        private void aplicarFiltros() {
            String texto = txtBuscar.getText() == null ? "" : txtBuscar.getText().trim().toLowerCase();
            String tipoSeleccionado = cmbFiltroTipo.getValue();

            listaFiltrada.setPredicate(v -> {
                boolean coincideTipo = tipoSeleccionado == null || "Todos".equals(tipoSeleccionado)
                        || v.getTipo().equalsIgnoreCase(tipoSeleccionado);

                boolean coincideTexto = texto.isEmpty()
                        || v.getCodigo().toLowerCase().contains(texto)
                        || v.getDescripcionProveedor().toLowerCase().contains(texto);

                return coincideTipo && coincideTexto;
            });
        }

        @FXML
        private void abrirFormularioNuevo() {
            mostrarVentanaFormulario(null);
        }

        @FXML
        private void abrirFormularioEditar() {
            Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione un vehículo de la tabla para editar.");
                return;
            }
            mostrarVentanaFormulario(seleccionado);
        }

        private void mostrarVentanaFormulario(Vehiculo vehiculoEditar) {
            Stage stage = new Stage();
            stage.setTitle(vehiculoEditar == null ? "Registrar Vehículo" : "Editar Vehículo: " + vehiculoEditar.getCodigo());
            stage.initModality(Modality.APPLICATION_MODAL);

            TextField txtRutProv = new TextField();
            txtRutProv.setPromptText("76.123.456-7");
            Button btnBuscarProv = new Button("Buscar");
            TextField txtRazonSocial = new TextField();
            TextField txtCorreo = new TextField();
            ComboBox<String> cmbPaisOrigen = new ComboBox<>(FXCollections.observableArrayList(
                    "Japón", "Corea del Sur", "Estados Unidos", "Alemania", "China", "México"));

            ComboBox<String> cmbTipo = new ComboBox<>(FXCollections.observableArrayList("Automóvil", "SUV", "Camioneta"));
            TextField txtCodigo = new TextField();
            txtCodigo.setPromptText("Ej: CON1045");
            TextField txtMarca = new TextField();
            TextField txtModelo = new TextField();
            TextField txtAnio = new TextField();
            DatePicker dpFechaIngreso = new DatePicker(LocalDate.now());
            TextField txtPrecioBase = new TextField();
            txtPrecioBase.setPromptText("5000000 - 150000000");
            CheckBox chkEsNuevo = new CheckBox("Vehículo Nuevo");
            chkEsNuevo.setSelected(true);
            ComboBox<String> cmbEstado = new ComboBox<>(FXCollections.observableArrayList(
                    "En Preparación", "Disponible", "Reservado", "Vendido"));

            ComboBox<String> cmbCarroceria = new ComboBox<>(FXCollections.observableArrayList("Sedán", "Hatchback", "Coupé"));
            ComboBox<String> cmbTransmision = new ComboBox<>(FXCollections.observableArrayList("Manual", "Automática"));
            TextField txtAsientos = new TextField();
            ComboBox<String> cmbTraccion = new ComboBox<>(FXCollections.observableArrayList("4x2", "AWD", "4x4"));
            TextField txtCarga = new TextField();
            ComboBox<String> cmbCabina = new ComboBox<>(FXCollections.observableArrayList("Simple", "Doble"));

            Runnable actualizarCampos = () -> {
                String t = cmbTipo.getValue();
                boolean auto = "Automóvil".equals(t);
                boolean suv = "SUV".equals(t);
                boolean cam = "Camioneta".equals(t);
                cmbCarroceria.setDisable(!auto);
                cmbTransmision.setDisable(!auto);
                txtAsientos.setDisable(!suv);
                cmbTraccion.setDisable(!suv);
                txtCarga.setDisable(!cam);
                cmbCabina.setDisable(!cam);
            };
            cmbTipo.valueProperty().addListener((o, a, b) -> actualizarCampos.run());

            btnBuscarProv.setOnAction(e -> {
                String rut = txtRutProv.getText().trim();
                if (rut.isEmpty()) {
                    mostrarAlerta(Alert.AlertType.WARNING, "Validación", "Ingrese un RUT para buscar.");
                    return;
                }
                try {
                    Proveedor p = repository.buscarProveedorPorRut(rut);
                    if (p != null) {
                        txtRazonSocial.setText(p.getRazonSocial());
                        txtCorreo.setText(p.getCorreoContacto());
                        cmbPaisOrigen.setValue(p.getPaisOrigen());
                    } else {
                        mostrarAlerta(Alert.AlertType.INFORMATION, "Aviso", "Proveedor nuevo. Complete sus datos.");
                    }
                } catch (SQLException ex) {
                    mostrarAlerta(Alert.AlertType.ERROR, "Error", ex.getMessage());
                }
            });

            if (vehiculoEditar == null) {
                cmbTipo.setValue("Automóvil");
                cmbEstado.setValue("En Preparación");
                cmbEstado.setDisable(true);
                actualizarCampos.run();
            } else {
                txtCodigo.setText(vehiculoEditar.getCodigo());
                txtCodigo.setDisable(true);
                cmbTipo.setValue(vehiculoEditar.getTipo());
                cmbTipo.setDisable(true);
                cmbEstado.setDisable(false);

                txtMarca.setText(vehiculoEditar.getMarca());
                txtModelo.setText(vehiculoEditar.getModelo());
                txtAnio.setText(String.valueOf(vehiculoEditar.getAnio()));
                dpFechaIngreso.setValue(vehiculoEditar.getFechaIngreso());
                txtPrecioBase.setText(String.valueOf((long) vehiculoEditar.getPrecioBase()));
                chkEsNuevo.setSelected(vehiculoEditar.isEsNuevo());
                cmbEstado.setValue(vehiculoEditar.getEstadoComercial());

                Proveedor p = vehiculoEditar.getProveedor();
                txtRutProv.setText(p.getRutEmpresa());
                txtRazonSocial.setText(p.getRazonSocial());
                txtCorreo.setText(p.getCorreoContacto());
                cmbPaisOrigen.setValue(p.getPaisOrigen());

                actualizarCampos.run();
                if (vehiculoEditar instanceof Automovil a) {
                    cmbCarroceria.setValue(a.getTipoCarroceria());
                    cmbTransmision.setValue(a.getTipoTransmision());
                } else if (vehiculoEditar instanceof Suv s) {
                    txtAsientos.setText(String.valueOf(s.getCorridasAsientos()));
                    cmbTraccion.setValue(s.getTraccion());
                } else if (vehiculoEditar instanceof Camioneta c) {
                    txtCarga.setText(String.valueOf(c.getCapacidadCarga()));
                    cmbCabina.setValue(c.getTipoCabina());
                }
            }

            GridPane grid = new GridPane();
            grid.setHgap(10);
            grid.setVgap(8);

            int r = 0;
            grid.add(new Label("RUT Proveedor:"), 0, r);
            grid.add(new HBox(6, txtRutProv, btnBuscarProv), 1, r++);
            grid.add(new Label("Razón Social:"), 0, r);
            grid.add(txtRazonSocial, 1, r++);
            grid.add(new Label("Correo:"), 0, r);
            grid.add(txtCorreo, 1, r++);
            grid.add(new Label("País Origen:"), 0, r);
            grid.add(cmbPaisOrigen, 1, r++);
            grid.add(new Separator(), 0, r++, 2, 1);

            grid.add(new Label("Tipo Vehículo:"), 0, r);
            grid.add(cmbTipo, 1, r++);
            grid.add(new Label("Código:"), 0, r);
            grid.add(txtCodigo, 1, r++);
            grid.add(new Label("Marca:"), 0, r);
            grid.add(txtMarca, 1, r++);
            grid.add(new Label("Modelo:"), 0, r);
            grid.add(txtModelo, 1, r++);
            grid.add(new Label("Año (2015-2026):"), 0, r);
            grid.add(txtAnio, 1, r++);
            grid.add(new Label("Fecha Ingreso:"), 0, r);
            grid.add(dpFechaIngreso, 1, r++);
            grid.add(new Label("Precio Base ($):"), 0, r);
            grid.add(txtPrecioBase, 1, r++);
            grid.add(new Label("Condición:"), 0, r);
            grid.add(chkEsNuevo, 1, r++);
            grid.add(new Label("Estado Comercial:"), 0, r);
            grid.add(cmbEstado, 1, r++);
            grid.add(new Separator(), 0, r++, 2, 1);

            grid.add(new Label("[Auto] Carrocería:"), 0, r);
            grid.add(cmbCarroceria, 1, r++);
            grid.add(new Label("[Auto] Transmisión:"), 0, r);
            grid.add(cmbTransmision, 1, r++);
            grid.add(new Label("[SUV] Asientos (2-3):"), 0, r);
            grid.add(txtAsientos, 1, r++);
            grid.add(new Label("[SUV] Tracción:"), 0, r);
            grid.add(cmbTraccion, 1, r++);
            grid.add(new Label("[Camioneta] Carga (kg):"), 0, r);
            grid.add(txtCarga, 1, r++);
            grid.add(new Label("[Camioneta] Cabina:"), 0, r);
            grid.add(cmbCabina, 1, r++);

            Button btnCancelar = new Button("Cancelar");
            Button btnGuardar = new Button("Guardar");
            btnCancelar.setOnAction(e -> stage.close());
            btnGuardar.setOnAction(e -> {
                try {
                    String rut = txtRutProv.getText().trim();
                    String razon = txtRazonSocial.getText().trim();
                    String correo = txtCorreo.getText().trim();
                    String pais = cmbPaisOrigen.getValue();

                    if (!rut.matches("^\\d{2}\\.\\d{3}\\.\\d{3}-[0-9kK]$")) {
                        throw new IllegalArgumentException("RUT inválido. Formato: XX.XXX.XXX-X (Ej: 76.123.456-7)");
                    }
                    if (razon.isEmpty() || correo.isEmpty() || !correo.contains("@") || pais == null) {
                        throw new IllegalArgumentException("Complete todos los datos válidos del proveedor.");
                    }

                    String codigo = txtCodigo.getText().trim().toUpperCase();
                    if (!codigo.matches("^[A-Z]{3}\\d{4}$")) {
                        throw new IllegalArgumentException("El código debe tener 3 letras mayúsculas y 4 dígitos (Ej: CON1045).");
                    }

                    String marca = txtMarca.getText().trim();
                    String modelo = txtModelo.getText().trim();
                    if (marca.isEmpty() || modelo.isEmpty()) {
                        throw new IllegalArgumentException("Marca y modelo son obligatorios.");
                    }

                    int anio;
                    double precioBase;
                    try {
                        anio = Integer.parseInt(txtAnio.getText().trim());
                        precioBase = Double.parseDouble(txtPrecioBase.getText().trim());
                    } catch (NumberFormatException ex) {
                        throw new IllegalArgumentException("Año y precio base deben ser numéricos.");
                    }

                    if (anio < 2015 || anio > 2026) {
                        throw new IllegalArgumentException("El año debe estar entre 2015 y 2026.");
                    }
                    if (precioBase < 5000000 || precioBase > 150000000) {
                        throw new IllegalArgumentException("El precio base debe estar entre $5.000.000 y $150.000.000.");
                    }

                    LocalDate fecha = dpFechaIngreso.getValue();
                    if (fecha == null || fecha.isAfter(LocalDate.now())) {
                        throw new IllegalArgumentException("La fecha de ingreso es obligatoria y no puede ser futura.");
                    }

                    boolean esNuevo = chkEsNuevo.isSelected();
                    String estado = cmbEstado.getValue();
                    String tipo = cmbTipo.getValue();
                    Proveedor prov = new Proveedor(rut, razon, correo, pais);

                    Vehiculo v = switch (tipo) {
                        case "Automóvil" -> {
                            if (cmbCarroceria.getValue() == null || cmbTransmision.getValue() == null) {
                                throw new IllegalArgumentException("Seleccione carrocería y transmisión.");
                            }
                            yield new Automovil(codigo, marca, modelo, anio, fecha, precioBase, esNuevo, estado, prov,
                                    cmbCarroceria.getValue(), cmbTransmision.getValue());
                        }
                        case "SUV" -> {
                            int asientos;
                            try {
                                asientos = Integer.parseInt(txtAsientos.getText().trim());
                            } catch (NumberFormatException ex) {
                                throw new IllegalArgumentException("Las corridas de asientos deben ser un número.");
                            }
                            if (asientos < 2 || asientos > 3) {
                                throw new IllegalArgumentException("Las corridas de asientos deben ser 2 o 3.");
                            }
                            if (cmbTraccion.getValue() == null) {
                                throw new IllegalArgumentException("Seleccione la tracción.");
                            }
                            yield new Suv(codigo, marca, modelo, anio, fecha, precioBase, esNuevo, estado, prov,
                                    asientos, cmbTraccion.getValue());
                        }
                        case "Camioneta" -> {
                            int carga;
                            try {
                                carga = Integer.parseInt(txtCarga.getText().trim());
                            } catch (NumberFormatException ex) {
                                throw new IllegalArgumentException("La carga debe ser un número.");
                            }
                            if (carga < 500 || carga > 1500) {
                                throw new IllegalArgumentException("La carga debe estar entre 500 y 1500 kg.");
                            }
                            if (cmbCabina.getValue() == null) {
                                throw new IllegalArgumentException("Seleccione el tipo de cabina.");
                            }
                            yield new Camioneta(codigo, marca, modelo, anio, fecha, precioBase, esNuevo, estado, prov,
                                    carga, cmbCabina.getValue());
                        }
                        default -> throw new IllegalArgumentException("Tipo no válido.");
                    };

                    if (vehiculoEditar == null) {
                        repository.registrarVehiculo(v);
                    } else {
                        repository.editarVehiculo(v);
                    }

                    cargarDatos();
                    stage.close();
                } catch (IllegalArgumentException | SQLException ex) {
                    mostrarAlerta(Alert.AlertType.ERROR, "Error", ex.getMessage());
                }
            });

            HBox botones = new HBox(10, btnCancelar, btnGuardar);
            botones.setAlignment(Pos.CENTER_RIGHT);

            VBox contenedor = new VBox(12, grid, botones);
            contenedor.setPadding(new Insets(18));

            ScrollPane scroll = new ScrollPane(contenedor);
            scroll.setFitToWidth(true);

            stage.setScene(new Scene(scroll, 460, 640));
            stage.showAndWait();
        }

        @FXML
        private void eliminarVehiculo() {
            Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione un vehículo de la tabla para eliminar.");
                return;
            }

            Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacion.setTitle("Confirmar eliminación");
            confirmacion.setHeaderText("¿Eliminar vehículo " + seleccionado.getCodigo() + "?");
            confirmacion.setContentText("Esta acción eliminará el registro de la base de datos.");

            Optional<ButtonType> resultado = confirmacion.showAndWait();
            if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
                try {
                    repository.eliminarVehiculo(seleccionado.getCodigo());
                    cargarDatos();
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Eliminado", "Vehículo eliminado correctamente.");
                } catch (SQLException e) {
                    mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
                }
            }
        }

        @FXML
        private void verPromocion() {
            Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione un vehículo de la tabla.");
                return;
            }

            if (seleccionado instanceof Promocionable promo) {
                double precioConBono = promo.aplicarBonoFinanciamiento(10.0);
                String mensaje = promo.generarEtiquetaPromocional() +
                        "\nPrecio Final con 10% descuento: " + formatoMoneda.format(precioConBono);
                mostrarAlerta(Alert.AlertType.INFORMATION, "Información Promocional", mensaje);
            } else {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Sin promoción", "Las camionetas no aplican a promociones.");
            }
        }

        private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
            Alert alert = new Alert(tipo);
            alert.setTitle(titulo);
            alert.setHeaderText(null);
            alert.setContentText(mensaje);
            alert.showAndWait();
        }
    }
}
