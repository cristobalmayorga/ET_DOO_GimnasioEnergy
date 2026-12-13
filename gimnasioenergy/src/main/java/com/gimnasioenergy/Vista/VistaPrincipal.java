package com.gimnasioenergy.Vista;

import java.sql.SQLException;
import java.util.ArrayList;

import com.gimnasioenergy.Controller.MembresiaController;
import com.gimnasioenergy.Controller.SociosController;
import com.gimnasioenergy.Modelo.Membresia;
import com.gimnasioenergy.Modelo.Socio;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class VistaPrincipal
{
    private TableView<Socio> tabla_socios;
    private TableView<Membresia> tabla_membresias;

    private ObservableList<Socio> ol_socios = FXCollections.observableArrayList();
    private ObservableList<Membresia> ol_membresias = FXCollections.observableArrayList();

    private VBox vb_tabla_socios;
    private VBox vb_tabla_membresias;

    private final SociosController sController = new SociosController();
    private final MembresiaController mController = new MembresiaController();

    private Integer id_socio_db;
    private String rut_socio;
    private String nombre_socio;
    private String correo_socio;

    private TextField tf_rut_socio;
    private TextField tf_nombre_socio;
    private TextField tf_correo_socio;

    private Button btn_agregar_socio;
    private Button btn_actualizar_socio;
    private Button btn_eliminar_socio;
    private Button btn_limpiar_socio;

    private TextField tf_buscar_membresia;

    private Button btn_agregar_membresia;
    private Button btn_actualizar_membresia;
    private Button btn_eliminar_membresia;

    private Label lbl_total_membresias;
    private Label lbl_total_mensualidades;

    private VBox vb_parametros_socio;
    private VBox vb_parametros_membresia;

    private HBox hb_final;

    private ArrayList<String> errores = new ArrayList<>();

    private Alert alerta = new Alert(Alert.AlertType.ERROR);

    public HBox getVista() throws SQLException
    {
        vb_parametros_socio = parametrosSocios();
        vb_tabla_socios = tablaSocios();

        vb_parametros_membresia = parametrosMembresia();
        vb_tabla_membresias = tablaMembresias();

        VBox vb_socios = new VBox(10,
            vb_parametros_socio,
            vb_tabla_socios
        );

        VBox vb_membresias = new VBox(10,
            vb_parametros_membresia,
            vb_tabla_membresias
        );

        actualizarIndicadores();

        hb_final = new HBox(10, vb_socios, vb_membresias);

        return hb_final;
    }

    /* Los botones que se encuentran en un lado de socios */

    public VBox parametrosSocios() throws SQLException
    {
        tf_rut_socio = new TextField();
        tf_rut_socio.setPromptText("RUT");

        tf_nombre_socio = new TextField();
        tf_nombre_socio.setPromptText("NOMBRE");

        tf_correo_socio = new TextField();
        tf_correo_socio.setPromptText("CORREO");

        btn_agregar_socio = new Button("AGREGAR");
        btn_agregar_socio.setStyle("-fx-background-color: #4aff02");

        btn_agregar_socio.setOnAction(e ->
        {
            try
            {
                agregarSocio();
            }
            catch (SQLException xc)
            {
                mostrarAlerta(xc.getMessage());
            }
        });

        btn_actualizar_socio = new Button("ACTUALIZAR");
        btn_actualizar_socio.setStyle("-fx-background-color: #00c3ff");

        btn_actualizar_socio.setOnAction(e ->
        {
            try
            {
                actualizarSocio();
            }
            catch (SQLException esc)
            {
                mostrarAlerta(esc.getMessage());
            }
        });

        btn_eliminar_socio = new Button("ELIMINAR");
        btn_eliminar_socio.setStyle("-fx-background-color: #ff0000a9");

        btn_eliminar_socio.setOnAction(e ->
        {
            try
            {
                eliminarSocio();
            }
            catch (SQLException exc)
            {
                mostrarAlerta(exc.getMessage());
            }
        });

        btn_limpiar_socio = new Button("LIMPIAR");
        btn_limpiar_socio.setStyle("-fx-background-color: #beff0a");

        btn_limpiar_socio.setOnAction(e ->
        {
            limpiarSocio();
        });

        vb_parametros_socio = new VBox(10,
            tf_rut_socio,
            tf_nombre_socio,
            tf_correo_socio,
            btn_agregar_socio,
            btn_actualizar_socio,
            btn_eliminar_socio,
            btn_limpiar_socio
        );

        return vb_parametros_socio;
    }

    public void agregarSocio() throws SQLException
    {
        rut_socio = tf_rut_socio.getText();
        nombre_socio = tf_nombre_socio.getText();
        correo_socio = tf_correo_socio.getText();

        Socio socio = new Socio(
            rut_socio,
            nombre_socio,
            correo_socio
        );

        errores = sController.guardar(socio);

        if (!errores.isEmpty())
        {
            mostrarAlerta(String.join("\n", errores));
            return;
        }

        ol_socios.setAll(sController.obtenerTodos());

        limpiarSocio();
    }

    public void actualizarSocio() throws SQLException
    {
        if (id_socio_db == null)
        {
            mostrarAlerta("Debe seleccionar un socio.");
            return;
        }

        rut_socio = tf_rut_socio.getText();
        nombre_socio = tf_nombre_socio.getText();
        correo_socio = tf_correo_socio.getText();

        Socio socio = new Socio(
            id_socio_db,
            rut_socio,
            nombre_socio,
            correo_socio
        );

        errores = sController.actualizar(socio);

        if (!errores.isEmpty())
        {
            mostrarAlerta(String.join("\n", errores));
            return;
        }

        ol_socios.setAll(sController.obtenerTodos());

        cargarMembresias();

        limpiarSocio();
    }

    public void eliminarSocio() throws SQLException
    {
        if (id_socio_db == null)
        {
            mostrarAlerta("Debe seleccionar un socio.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar socio");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Desea eliminar el socio?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
            == ButtonType.OK)
        {
            boolean respuesta = sController.eliminar(id_socio_db);

            if (respuesta == true)
            {
                ol_socios.setAll(sController.obtenerTodos());

                limpiarSocio();
            }
            else
            {
                mostrarAlerta("No se pudo eliminar el socio.");
            }
        }
    }

    public void limpiarSocio()
    {
        tf_rut_socio.setText("");
        tf_nombre_socio.setText("");
        tf_correo_socio.setText("");

        id_socio_db = null;

        tabla_socios.getSelectionModel().clearSelection();
    }

    /* Los botones que se encuentran en un lado de membresias */

    public VBox parametrosMembresia()
    {
        tf_buscar_membresia = new TextField();
        tf_buscar_membresia.setPromptText("BUSCAR MEMBRESIA");

        btn_agregar_membresia = new Button("AGREGAR");
        btn_agregar_membresia.setStyle("-fx-background-color: #4aff02");

        btn_agregar_membresia.setOnAction(e ->
        {
            agregarMembresia();
        });

        btn_actualizar_membresia = new Button("ACTUALIZAR");
        btn_actualizar_membresia.setStyle("-fx-background-color: #00c3ff");

        btn_actualizar_membresia.setOnAction(e ->
        {
            actualizarMembresia();
        });

        btn_eliminar_membresia = new Button("ELIMINAR");
        btn_eliminar_membresia.setStyle("-fx-background-color: #ff0000a9");

        btn_eliminar_membresia.setOnAction(e ->
        {
            eliminarMembresia();
        });

        lbl_total_membresias = new Label();
        lbl_total_mensualidades = new Label();

        HBox hb_botones = new HBox(10,
            btn_agregar_membresia,
            btn_actualizar_membresia,
            btn_eliminar_membresia
        );

        vb_parametros_membresia = new VBox(10,
            tf_buscar_membresia,
            hb_botones,
            lbl_total_membresias,
            lbl_total_mensualidades
        );

        return vb_parametros_membresia;
    }

    public void agregarMembresia()
    {
        if (ol_socios.isEmpty())
        {
            mostrarAlerta("Debe registrar un socio primero.");
            return;
        }

        VistaFormulario formulario = new VistaFormulario();

        boolean respuesta = formulario.mostrarFormulario(
            new ArrayList<>(ol_socios),
            null
        );

        if (respuesta == true)
        {
            cargarMembresias();
        }
    }

    public void actualizarMembresia()
    {
        Membresia membresia = tabla_membresias
            .getSelectionModel().getSelectedItem();

        if (membresia == null)
        {
            mostrarAlerta("Debe seleccionar una membresia.");
            return;
        }

        VistaFormulario formulario = new VistaFormulario();

        boolean respuesta = formulario.mostrarFormulario(
            new ArrayList<>(ol_socios),
            membresia
        );

        if (respuesta == true)
        {
            cargarMembresias();
        }
    }

    public void eliminarMembresia()
    {
        Membresia membresia = tabla_membresias
            .getSelectionModel().getSelectedItem();

        if (membresia == null)
        {
            mostrarAlerta("Debe seleccionar una membresia.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar membresia");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Desea eliminar la membresia?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
            == ButtonType.OK)
        {
            boolean respuesta = mController.eliminar(membresia.getMem());

            if (respuesta == true)
            {
                cargarMembresias();
            }
            else
            {
                mostrarAlerta("No se pudo eliminar la membresia.");
            }
        }
    }

    public VBox tablaSocios() throws SQLException
    {
        tabla_socios = new TableView<>();

        TableColumn<Socio, Integer> columna_id = new TableColumn<>();
        columna_id.setCellValueFactory(new PropertyValueFactory<>("id"));
        columna_id.setText("ID");

        TableColumn<Socio, String> columna_rut = new TableColumn<>();
        columna_rut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        columna_rut.setText("RUT");

        TableColumn<Socio, String> columna_nombre = new TableColumn<>();
        columna_nombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        columna_nombre.setText("NOMBRE");

        TableColumn<Socio, String> columna_correo = new TableColumn<>();
        columna_correo.setCellValueFactory(new PropertyValueFactory<>("correo"));
        columna_correo.setText("CORREO");

        tabla_socios.getColumns().clear();

        tabla_socios.getColumns().setAll(columna_id,columna_rut,columna_nombre,columna_correo);

        tabla_socios.setItems(ol_socios);

        ArrayList<Socio> lista_socios = sController.obtenerTodos();

        if (lista_socios != null)
        {
            ol_socios.setAll(lista_socios);

            System.out.println("Las filas se registraron exitosamente dentro de la tabla de socios");
        }

        tabla_socios.getSelectionModel().selectedItemProperty().addListener(
            (obs, antiguo, nuevo) ->
        {
            if (nuevo == null)
            {
                id_socio_db = null;
                return;
            }

            id_socio_db = nuevo.getId();

            rellenarCamposSocio(nuevo);
        });

        vb_tabla_socios = new VBox(10, tabla_socios);

        return vb_tabla_socios;
    }

    public void rellenarCamposSocio(Socio socio)
    {
        tf_rut_socio.setText(socio.getRut());
        tf_nombre_socio.setText(socio.getNombre());
        tf_correo_socio.setText(socio.getCorreo());
    }

    public VBox tablaMembresias() throws SQLException
    {
        tabla_membresias = new TableView<>();

        TableColumn<Membresia, Integer> columna_mem = new TableColumn<>();
        columna_mem.setCellValueFactory(new PropertyValueFactory<>("mem"));
        columna_mem.setText("MEM");

        TableColumn<Membresia, String> columna_tipo = new TableColumn<>();
        columna_tipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        columna_tipo.setText("TIPO");

        TableColumn<Membresia, String> columna_codigo = new TableColumn<>();
        columna_codigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        columna_codigo.setText("CODIGO");

        TableColumn<Membresia, String> columna_estado = new TableColumn<>();
        columna_estado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        columna_estado.setText("ESTADO");

        TableColumn<Membresia, Double> columna_precio_base = new TableColumn<>();
        columna_precio_base.setCellValueFactory(new PropertyValueFactory<>("precio_base"));
        columna_precio_base.setText("PRECIO BASE");

        TableColumn<Membresia, Integer> columna_meses = new TableColumn<>();
        columna_meses.setCellValueFactory(new PropertyValueFactory<>("meses"));
        columna_meses.setText("MESES");

        TableColumn<Membresia, String> columna_socio_nombre = new TableColumn<>();
        columna_socio_nombre.setCellValueFactory(new PropertyValueFactory<>("socio_nombre"));
        columna_socio_nombre.setText("NOMBRE DEL SOCIO");

        /* COLUMNAS DEL PLAN BASICO */

        TableColumn<Membresia, Integer> columna_dias_por_semana = new TableColumn<>();
        columna_dias_por_semana.setCellValueFactory(new PropertyValueFactory<>("dias_por_semana"));
        columna_dias_por_semana.setText("DIAS POR SEMANA");

        TableColumn<Membresia, Boolean> columna_acceso_casillero = new TableColumn<>();
        columna_acceso_casillero.setCellValueFactory(new PropertyValueFactory<>("acceso_casillero"));
        columna_acceso_casillero.setText("¿TIENE ACCESO A CASILLERO?");

        /* COLUMNAS DEL PLAN FULL */

        TableColumn<Membresia, Integer> columna_clases_grupales = new TableColumn<>();
        columna_clases_grupales.setCellValueFactory(new PropertyValueFactory<>("clases_grupales"));
        columna_clases_grupales.setText("CLASES GRUPALES");

        TableColumn<Membresia, Boolean> columna_entrenador_personal = new TableColumn<>();
        columna_entrenador_personal.setCellValueFactory(new PropertyValueFactory<>("entrenador_personal"));
        columna_entrenador_personal.setText("¿TIENE ENTRENADOR PERSONAL?");

        TableColumn<Membresia, Double> columna_mensualidad = new TableColumn<>();
        columna_mensualidad.setCellValueFactory(new PropertyValueFactory<>("calcularMensualidad"));
        columna_mensualidad.setText("MENSUALIDAD");

        tabla_membresias.getColumns().setAll(columna_mem,columna_tipo,columna_codigo,columna_estado,columna_precio_base,columna_meses,columna_socio_nombre,
            columna_dias_por_semana,columna_acceso_casillero,columna_clases_grupales,columna_entrenador_personal,columna_mensualidad);

        ArrayList<Membresia> lista_membresias = mController.obtenerTodos();

        if (lista_membresias != null)
        {
            ol_membresias.setAll(lista_membresias);

            System.out.println("Las filas se registraron exitosamente dentro de la tabla de membresias");
        }
        else
        {
            mostrarAlerta("No se pudieron cargar las membresias.");
        }

        /* BUSQUEDA DE MEMBRESIAS */

        FilteredList<Membresia> filtro = new FilteredList<>(
            ol_membresias,
            m -> true
        );

        tf_buscar_membresia.textProperty().addListener(
            (obs, antiguo, nuevo) ->
        {
            filtro.setPredicate(membresia ->
            {
                if (nuevo == null || nuevo.isBlank())
                {
                    return true;
                }

                String buscar = nuevo.toLowerCase();

                return membresia.getCodigo().toLowerCase().contains(buscar)
                    || membresia.getTipo().toLowerCase().contains(buscar)
                    || membresia.getEstado().toLowerCase().contains(buscar)
                    || membresia.getSocio_nombre().toLowerCase().contains(buscar);
            });
        });

        tabla_membresias.setItems(filtro);

        vb_tabla_membresias = new VBox(10, tabla_membresias);

        return vb_tabla_membresias;
    }

    /* ACTUALIZAR TABLA DE MEMBRESIAS */

    public void cargarMembresias()
    {
        ArrayList<Membresia> lista_membresias = mController.obtenerTodos();

        if (lista_membresias != null)
        {
            ol_membresias.setAll(lista_membresias);

            actualizarIndicadores();
        }
        else
        {
            mostrarAlerta("No se pudieron cargar las membresias.");
        }
    }

    /* INDICADORES DEL REQUISITO B3 */

    public void actualizarIndicadores()
    {
        Integer cantidad = ol_membresias.size();

        Double total = 0.0;

        for (Membresia membresia : ol_membresias)
        {
            total = total + membresia.getCalcularMensualidad();
        }

        lbl_total_membresias.setText(
            "TOTAL DE MEMBRESIAS: " + cantidad
        );

        lbl_total_mensualidades.setText(
            "TOTAL MENSUALIDADES: $" + total
        );
    }

    public void mostrarAlerta(String mensaje)
    {
        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
