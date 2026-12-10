package com.gimnasioenergy.Vista;

import java.util.ArrayList;

import com.gimnasioenergy.Controller.MembresiaController;
import com.gimnasioenergy.Modelo.Membresia;
import com.gimnasioenergy.Modelo.PlanBasico;
import com.gimnasioenergy.Modelo.PlanFull;
import com.gimnasioenergy.Modelo.Socio;

import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.stage.Modality;
import javafx.geometry.Insets;
import javafx.util.StringConverter;

public class VistaFormulario
{
    private MembresiaController mController = new MembresiaController();

    private Stage stage;

    private TextField tf_codigo;
    private TextField tf_precio_base;
    private TextField tf_meses;
    private TextField tf_dias_por_semana;
    private TextField tf_clases_grupales;

    private ComboBox<Socio> cb_socio;
    private ComboBox<String> cb_tipo;
    private ComboBox<String> cb_estado;

    private CheckBox chk_acceso_casillero;
    private CheckBox chk_entrenador_personal;

    private Button btn_guardar;
    private Button btn_cancelar;

    private Membresia membresia_seleccionada;
    private boolean guardado = false;

    public boolean mostrarFormulario(ArrayList<Socio> socios, Membresia membresia)
    {
        membresia_seleccionada = membresia;
        guardado = false;

        stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);

        tf_codigo = new TextField();
        tf_codigo.setPromptText("MEM-001");

        tf_precio_base = new TextField();
        tf_precio_base.setPromptText("Precio base");

        tf_meses = new TextField();
        tf_meses.setPromptText("Cantidad de meses");

        cb_socio = new ComboBox<>();
        cb_socio.getItems().setAll(socios);
        cb_socio.setPromptText("Seleccione un socio");

        cb_socio.setConverter(new StringConverter<Socio>()
        {
            @Override
            public String toString(Socio socio)
            {
                if (socio == null)
                {
                    return "";
                }

                return socio.getNombre();
            }

            @Override
            public Socio fromString(String texto)
            {
                return null;
            }
        });

        cb_tipo = new ComboBox<>();
        cb_tipo.getItems().addAll("BASICO", "FULL");
        cb_tipo.setPromptText("Seleccione un plan");

        cb_estado = new ComboBox<>();
        cb_estado.getItems().addAll("Pendiente", "Activa", "Finalizada");
        cb_estado.setValue("Pendiente");


        tf_dias_por_semana = new TextField();
        tf_dias_por_semana.setPromptText("Dias por semana");

        chk_acceso_casillero = new CheckBox("Acceso a casillero");


        tf_clases_grupales = new TextField();
        tf_clases_grupales.setPromptText("Clases grupales");

        chk_entrenador_personal = new CheckBox("Entrenador personal");

        cb_tipo.setOnAction(e ->
        {
            cambiarTipo();
        });


        btn_guardar = new Button("GUARDAR");
        btn_guardar.setStyle("-fx-background-color: #4aff02");

        btn_guardar.setOnAction(e ->
        {
            guardarMembresia();
        });

        btn_cancelar = new Button("CANCELAR");
        btn_cancelar.setStyle("-fx-background-color: #ff0000a9");

        btn_cancelar.setOnAction(e ->
        {
            stage.close();
        });

        HBox hb_botones = new HBox(10, btn_guardar, btn_cancelar);

        VBox vb_formulario = new VBox(8,
            new Label("CODIGO"),
            tf_codigo,

            new Label("SOCIO"),
            cb_socio,

            new Label("TIPO DE PLAN"),
            cb_tipo,

            new Label("ESTADO"),
            cb_estado,

            new Label("PRECIO BASE"),
            tf_precio_base,

            new Label("MESES"),
            tf_meses,

            new Label("PLAN BASICO"),
            tf_dias_por_semana,
            chk_acceso_casillero,

            new Label("PLAN FULL"),
            tf_clases_grupales,
            chk_entrenador_personal,

            hb_botones
        );

        vb_formulario.setPadding(new Insets(15));

        if (membresia_seleccionada == null)
        {
            stage.setTitle("Registrar membresia");
            cb_estado.setDisable(true);
        }
        else
        {
            stage.setTitle("Modificar membresia");
            cargarDatos();
        }

        cambiarTipo();

        Scene scene = new Scene(vb_formulario, 400, 650);

        stage.setScene(scene);
        stage.showAndWait();

        return guardado;
    }


    public void cambiarTipo()
    {
        String tipo = cb_tipo.getValue();

        if ("BASICO".equals(tipo))
        {
            tf_dias_por_semana.setDisable(false);
            chk_acceso_casillero.setDisable(false);

            tf_clases_grupales.setDisable(true);
            chk_entrenador_personal.setDisable(true);
        }
        else if ("FULL".equals(tipo))
        {
            tf_dias_por_semana.setDisable(true);
            chk_acceso_casillero.setDisable(true);

            tf_clases_grupales.setDisable(false);
            chk_entrenador_personal.setDisable(false);
        }
        else
        {
            tf_dias_por_semana.setDisable(true);
            chk_acceso_casillero.setDisable(true);

            tf_clases_grupales.setDisable(true);
            chk_entrenador_personal.setDisable(true);
        }
    }

    public void cargarDatos()
    {
        tf_codigo.setText(membresia_seleccionada.getCodigo());

        tf_precio_base.setText(
            String.valueOf(membresia_seleccionada.getPrecio_base())
        );

        tf_meses.setText(
            String.valueOf(membresia_seleccionada.getMeses())
        );

        cb_tipo.setValue(membresia_seleccionada.getTipo());
        cb_estado.setValue(membresia_seleccionada.getEstado());

        for (Socio socio : cb_socio.getItems())
        {
            if (socio.getId().equals(membresia_seleccionada.getSocio().getId()))
            {
                cb_socio.setValue(socio);
                break;
            }
        }

        tf_codigo.setDisable(true);
        cb_tipo.setDisable(true);

        if (membresia_seleccionada instanceof PlanBasico)
        {
            PlanBasico basico = (PlanBasico) membresia_seleccionada;

            tf_dias_por_semana.setText(
                String.valueOf(basico.getDias_por_semana())
            );

            chk_acceso_casillero.setSelected(
                basico.getAcceso_casillero()
            );
        }
        else if (membresia_seleccionada instanceof PlanFull)
        {
            PlanFull full = (PlanFull) membresia_seleccionada;

            tf_clases_grupales.setText(
                String.valueOf(full.getClases_grupales())
            );

            chk_entrenador_personal.setSelected(
                full.getEntrenador_personal()
            );
        }
    }


    public void guardarMembresia()
    {
        try
        {
            String codigo = tf_codigo.getText();
            String tipo = cb_tipo.getValue();
            String estado = cb_estado.getValue();

            Double precio_base = Double.parseDouble(tf_precio_base.getText());
            Integer meses = Integer.parseInt(tf_meses.getText());

            Socio socio = cb_socio.getValue();

            Membresia membresia;

            if (socio == null)
            {
                mostrarAlerta("Debe seleccionar un socio.");
                return;
            }

            if ("BASICO".equals(tipo))
            {
                Integer dias_por_semana = Integer.parseInt(
                    tf_dias_por_semana.getText()
                );

                Boolean acceso_casillero = chk_acceso_casillero.isSelected();

                membresia = new PlanBasico(
                    codigo,
                    estado,
                    precio_base,
                    meses,
                    socio,
                    dias_por_semana,
                    acceso_casillero
                );
            }
            else if ("FULL".equals(tipo))
            {
                Integer clases_grupales = Integer.parseInt(
                    tf_clases_grupales.getText()
                );

                Boolean entrenador_personal = chk_entrenador_personal.isSelected();

                membresia = new PlanFull(
                    codigo,
                    estado,
                    precio_base,
                    meses,
                    socio,
                    clases_grupales,
                    entrenador_personal
                );
            }
            else
            {
                mostrarAlerta("Debe seleccionar un tipo de plan.");
                return;
            }

            ArrayList<String> errores;

            if (membresia_seleccionada == null)
            {
                errores = mController.guardar(membresia);
            }
            else
            {
                membresia.setMem(membresia_seleccionada.getMem());

                errores = mController.actualizar(membresia);
            }

            if (!errores.isEmpty())
            {
                mostrarAlerta(String.join("\n", errores));
                return;
            }

            guardado = true;
            stage.close();
        }
        catch (NumberFormatException e)
        {
            mostrarAlerta("Debe ingresar valores numericos validos.");
        }
    }


    public void mostrarAlerta(String mensaje)
    {
        Alert alerta = new Alert(Alert.AlertType.ERROR);

        alerta.setTitle("Error");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}