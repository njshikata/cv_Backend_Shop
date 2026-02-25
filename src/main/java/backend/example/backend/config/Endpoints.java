package backend.example.backend.config;

/**
 * Endpoints
 * Định nghĩa API theo từng quyền và method
 */
public class Endpoints {

    // ================= PUBLIC =================
    public static final String[] PUBLIC = {
            "/api/products/**",
            "/api/auth/**"
    };

    // ================= USER =================
    public static final String[] USER_GET = {

    };

    public static final String[] USER_POST = {

    };

    // ================= SELLER =================
    public static final String[] SELLER_GET = {

    };

    public static final String[] SELLER_POST = {

    };

    public static final String[] SELLER_PUT = {

    };

    public static final String[] SELLER_DELETE = {

    };

    // ================= ADMIN =================
    public static final String[] ADMIN_ALL = {

    };
}
