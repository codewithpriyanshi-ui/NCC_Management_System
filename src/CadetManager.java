import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/**
 * Manages NCC Cadets using ArrayList (ordered storage),
 * HashMap (fast search by Regt No), and HashSet (duplicate Regt No prevention).
 */
public class CadetManager implements ManagementInterface {
    private final ArrayList<Cadet> cadetList = new ArrayList<>();
    private final HashMap<String, Cadet> cadetMap = new HashMap<>();
    private final HashSet<String> regtNoSet = new HashSet<>();

    public void addCadet(Cadet cadet) throws DuplicateCadetException {
        if (cadet == null) {
            throw new IllegalArgumentException("Cadet object cannot be null.");
        }
        String regtNo = cadet.getRegtNo();
        if (regtNoSet.contains(regtNo)) {
            throw new DuplicateCadetException(
                "Duplicate cadet! Registration number '" + regtNo + "' already exists."
            );
        }
        regtNoSet.add(regtNo);
        cadetList.add(cadet);
        cadetMap.put(regtNo, cadet);
    }

    public Cadet searchCadet(String regtNo) throws CadetNotFoundException {
        String normalized = Cadet.validateRegtNo(regtNo);
        Cadet cadet = cadetMap.get(normalized);
        if (cadet == null) {
            throw new CadetNotFoundException("Cadet not found with Registration No: " + normalized);
        }
        return cadet;
    }

    public void updateCadet(String regtNo, String newName, String newPhone, String newBattalion, String newCertificate)
            throws CadetNotFoundException, InvalidCertificateException {
        Cadet cadet = searchCadet(regtNo);

        // Validate all new inputs before mutating so failed validation leaves object unchanged.
        String trimmedName = (newName == null || newName.trim().isEmpty()) ? cadet.getName() : newName.trim();
        String trimmedPhone = (newPhone == null || newPhone.trim().isEmpty()) ? cadet.getPhone() : newPhone.trim();
        String trimmedBattalion = (newBattalion == null || newBattalion.trim().isEmpty())
            ? cadet.getBattalion()
            : newBattalion.trim();
        String trimmedCert = (newCertificate == null || newCertificate.trim().isEmpty())
            ? cadet.getCertificate()
            : newCertificate.trim();

        Cadet validatedProbe = new Cadet(trimmedName, trimmedPhone, cadet.getRegtNo(), trimmedBattalion, trimmedCert);
        cadet.setName(validatedProbe.getName());
        cadet.setPhone(validatedProbe.getPhone());
        cadet.setBattalion(validatedProbe.getBattalion());
        cadet.setCertificate(validatedProbe.getCertificate());
    }

    public void deleteCadet(String regtNo) throws CadetNotFoundException {
        Cadet cadet = searchCadet(regtNo);
        cadetList.remove(cadet);
        cadetMap.remove(cadet.getRegtNo());
        regtNoSet.remove(cadet.getRegtNo());
    }

    public void viewAllCadets() {
        if (cadetList.isEmpty()) {
            System.out.println("No cadets registered yet.");
            return;
        }
        System.out.println("---------------------------------------------------------------------------------------");
        for (Cadet cadet : cadetList) {
            cadet.displayDetails();
        }
        System.out.println("---------------------------------------------------------------------------------------");
        System.out.println("Total Cadets: " + cadetList.size());
    }

    public ArrayList<Cadet> getAllCadets() {
        return new ArrayList<>(cadetList);
    }

    public boolean exists(String regtNo) {
        if (regtNo == null || regtNo.trim().isEmpty()) {
            return false;
        }
        return regtNoSet.contains(regtNo.trim().toUpperCase());
    }

    @Override
    public String getModuleName() {
        return "Cadet Management";
    }

    @Override
    public void displaySummary() {
        System.out.println("[" + getModuleName() + "] Registered Cadets: " + cadetList.size());
    }

    @Override
    public int getTotalCount() {
        return cadetList.size();
    }
}
