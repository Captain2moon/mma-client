package org.helmo.mma.admin.presentations.menu;

import org.helmo.mma.admin.domains.objet_value.IdRoom;
import org.helmo.mma.admin.domains.service.ExportService;
import org.helmo.mma.admin.presentations.MainPresenter;
import org.helmo.mma.admin.presentations.view.View;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class ExportActionTests {
    @Mock
    private MainPresenter mockPresenter;
    @Mock
    private View mockView;
    @Mock
    private ExportService mockProcessor;

    private MenuAction exportAction;

    private Path path;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        this.exportAction = new ExportAction(mockPresenter, mockView, mockProcessor);
        this.path = Paths.get("src", "test", "resources", "menu", "test_output", "mma.ics").toAbsolutePath();
    }

    @Test
    public void ShouldExportDataInFile_whenCallExecute() throws Exception {
        String idRoom = "LC1";
        String starDate = "2026-01-01";
        String endDate = "2026-01-15";
        String path = this.path.toString();
        List<String> fakeInputs = List.of(idRoom, starDate, endDate, path);

        when(mockView.exportData()).thenReturn(fakeInputs);
        when(mockPresenter.existIdRoom(idRoom)).thenReturn(true);

        exportAction.execute();

        verify(mockProcessor).processExport(eq(new IdRoom(idRoom)), eq(LocalDate.parse(starDate)), eq(LocalDate.parse(endDate)), eq(path));
        verify(mockView).show("Fichier ics créé, valide et contenant les occupations correspondantes");
        verify(mockPresenter).createCalandar();
    }

    @Test
    public void ShouldDoesNotExportData_whenCallExecuteWithNoRoomExists() throws Exception {
        String idRoom = "LC3";
        String starDate = "2026-01-01";
        String endDate = "2026-01-15";
        String path = this.path.toString();
        List<String> fakeInputs = List.of(idRoom, starDate, endDate, path);

        when(mockView.exportData()).thenReturn(fakeInputs);
        when(mockPresenter.existIdRoom(idRoom)).thenReturn(false);

        exportAction.execute();

        verify(mockView).show("\nFichier ics non créé\nSalle non trouvée\n");
        verify(mockPresenter).createCalandar();
    }

    @Test
    public void ShouldDoesNotExportData_whenCallExecuteWithNoRoomExistsAndInvalidDate() throws Exception {
        String idRoom = "LC3";
        String starDate = "2026-01-01";
        String endDate = "2025-01-15";
        String path = this.path.toString();
        List<String> fakeInputs = List.of(idRoom, starDate, endDate, path);

        when(mockView.exportData()).thenReturn(fakeInputs);
        when(mockPresenter.existIdRoom(idRoom)).thenReturn(false);

        exportAction.execute();

        verify(mockView).show("\nFichier ics non créé\nSalle non trouvée\nPériode invalide\n");
        verify(mockPresenter).createCalandar();
    }

    @Test
    public void ShouldDoesNotExportData_whenCallExecuteWithAllError() throws Exception {
        String idRoom = "LC3";
        String starDate = "2026-01-01";
        String endDate = "2025-01-15";
        String path = "hello";
        List<String> fakeInputs = List.of(idRoom, starDate, endDate, path);

        when(mockView.exportData()).thenReturn(fakeInputs);
        when(mockPresenter.existIdRoom(idRoom)).thenReturn(false);

        exportAction.execute();

        verify(mockView).show("\nFichier ics non créé\nSalle non trouvée\nPériode invalide\nChemin vers le fichier incorrect\n");
        verify(mockPresenter).createCalandar();
    }

}
