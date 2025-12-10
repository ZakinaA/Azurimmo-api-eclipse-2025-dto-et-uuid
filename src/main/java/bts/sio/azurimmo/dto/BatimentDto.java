package bts.sio.azurimmo.dto;

import java.util.List;
import java.util.UUID;
import lombok.Data;

@Data
public class BatimentDto {
	 
	 private UUID uuid;
	 private String adresse;
	 private String ville;
	 private List<AppartementDto> appartements;

}
