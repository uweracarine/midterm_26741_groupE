package WEDNESDAY26741.PRISON_MANAGEMENT_SYSTEM.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Arrays;

@RestController
@RequestMapping("/api/locations")
public class LocationController {

    // Static mapping of Rwandan provinces to districts
    private static final Map<String, List<String>> RWANDA_LOCATIONS = new HashMap<>();

    static {
        RWANDA_LOCATIONS.put("Kigali", Arrays.asList("Gasabo", "Kicukiro", "Nyarugenge"));
        RWANDA_LOCATIONS.put("Northern Province", Arrays.asList("Burera", "Gakenke", "Gicumbi", "Musanze", "Rulindo"));
        RWANDA_LOCATIONS.put("Southern Province",
                Arrays.asList("Gisagara", "Huye", "Kamonyi", "Muhanga", "Nyamagabe", "Nyanza", "Nyaruguru", "Ruhango"));
        RWANDA_LOCATIONS.put("Eastern Province",
                Arrays.asList("Bugesera", "Gatsibo", "Kayonza", "Kirehe", "Ngoma", "Nyagatare", "Rwamagana"));
        RWANDA_LOCATIONS.put("Western Province",
                Arrays.asList("Karongi", "Ngororero", "Nyabihu", "Nyamasheke", "Rubavu", "Rusizi", "Rutsiro"));
    }

    @GetMapping("/provinces")
    public ResponseEntity<List<String>> getProvinces() {
        return ResponseEntity.ok(List.copyOf(RWANDA_LOCATIONS.keySet()));
    }

    @GetMapping("/province/{province}/districts")
    public ResponseEntity<List<String>> getDistrictsByProvince(@PathVariable String province) {
        List<String> districts = RWANDA_LOCATIONS.get(province);
        if (districts == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(districts);
    }

    @GetMapping("/district/{districtName}/province")
    public ResponseEntity<Map<String, String>> getProvinceByDistrict(@PathVariable String districtName) {
        for (Map.Entry<String, List<String>> entry : RWANDA_LOCATIONS.entrySet()) {
            if (entry.getValue().stream().anyMatch(d -> d.equalsIgnoreCase(districtName))) {
                Map<String, String> response = new HashMap<>();
                response.put("district", districtName);
                response.put("province", entry.getKey());
                return ResponseEntity.ok(response);
            }
        }
        return ResponseEntity.notFound().build();
    }
}
