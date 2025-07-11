package org.helmo.mma.admin.domains.service;

import org.helmo.mma.admin.domains.repository.ExportRepository;
import org.helmo.mma.admin.domains.repository.SqlDataStorage;

public record ExportContext (Rooms rooms, Users users, SqlDataStorage sqlDataStorage, ExportRepository exportRepository) {}
