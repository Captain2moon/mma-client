package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.exception.ReadException;
import org.helmo.mma.admin.domains.exception.WriteFileException;
import org.helmo.mma.admin.domains.objet_value.IdRoom;

import java.time.LocalDate;

public interface ExportService {
    void processExport(IdRoom id, LocalDate start, LocalDate end, String path) throws ReadException, WriteFileException;
}
