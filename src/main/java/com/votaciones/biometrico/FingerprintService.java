package com.votaciones.biometrico;

import com.digitalpersona.uareu.*;

public class FingerprintService {

    private static final int FAR_THRESHOLD = Engine.PROBABILITY_ONE / 100000;

    private Reader reader;
    private Engine engine;

    public FingerprintService() throws Exception {
        ReaderCollection readers = UareUGlobal.GetReaderCollection();
        readers.GetReaders();

        if (readers.size() == 0) {
            throw new Exception("No hay lector de huellas conectado.");
        }

        reader = readers.get(0);
        reader.Open(Reader.Priority.EXCLUSIVE);
        engine = UareUGlobal.GetEngine();
        System.out.println("✓ Lector conectado: " + reader.GetDescription().name);
    }

    /** Captura una huella del lector y devuelve los bytes FMD */
    public byte[] capturarHuella() throws Exception {
        System.out.println("→ Coloca el dedo en el lector...");

        Reader.CaptureResult result = reader.Capture(
                Fid.Format.ISO_19794_4_2005,
                Reader.ImageProcessing.IMG_PROC_DEFAULT,
                500,
                -1
        );

        if (result == null || result.image == null)
            throw new Exception("Captura fallida: sin imagen.");
        if (result.quality == Reader.CaptureQuality.TIMED_OUT)
            throw new Exception("Tiempo de espera agotado. Intente de nuevo.");
        if (result.quality == Reader.CaptureQuality.CANCELED)
            throw new Exception("Captura cancelada.");

        Fmd fmd = engine.CreateFmd(result.image, Fmd.Format.ANSI_378_2004);
        System.out.println("✓ Huella capturada.");
        return fmd.getData();
    }

    /** Comparación 1:1 — compara huella capturada contra la almacenada */
    public boolean comparar(byte[] capturada, byte[] guardada) throws Exception {
        Fmd f1 = importarFmd(capturada);
        Fmd f2 = importarFmd(guardada);
        int score = engine.Compare(f1, 0, f2, 0);
        System.out.printf("   Score: %d (umbral: %d)%n", score, FAR_THRESHOLD);
        return score < FAR_THRESHOLD;
    }

    private Fmd importarFmd(byte[] bytes) throws UareUException {
        return UareUGlobal.GetImporter().ImportFmd(
                bytes, Fmd.Format.ANSI_378_2004, Fmd.Format.ANSI_378_2004);
    }

    public void cerrar() {
        try { reader.Close(); } catch (Exception ignored) {}
    }
}
