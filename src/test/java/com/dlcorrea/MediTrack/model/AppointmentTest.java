package com.dlcorrea.MediTrack.model;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.junit.Test;

/**
 * AppointmentTest
 */
public class AppointmentTest {

    @Test
    public void getter_propiedades_devuelveValoresCorrectos() {
        List<String> emails = List.of("test@email.com");

        Appointment app = new Appointment("1", "Paciente", "Cardio", 100.0, emails);

        Assert.assertEquals("1", app.getId());
        Assert.assertEquals("Paciente", app.getPatientName());
        Assert.assertEquals("Cardio", app.getSpecialty());
        Assert.assertEquals(Double.valueOf(100.0), app.getCostusd());
    }

    @Test
    public void getNotifyEmails_listaExternaModificada_mantieneTamanoInternoIntacto() {
        List<String> listaOriginal = new ArrayList<>();
        listaOriginal.add("original@email.com");
        Appointment app = new Appointment("1", "Paciente", "Cardio", 100.0, listaOriginal);

        listaOriginal.add("intruso@email.com");

        Assert.assertEquals(1, app.getNotifyEmails().size());
        Assert.assertNotSame(listaOriginal, app.getNotifyEmails());

    }
}
