package task1;

public enum DataType {
    INT, DOUBLE, BOOLEAN, STRING;

    public Object parse(String s) {
        if (s == null) return null;

        switch (this) {
            case INT:
                try { return Integer.parseInt(s.trim()); }
                catch (Exception e) { return null; }

            case DOUBLE:
                try { return Double.parseDouble(s.trim()); }
                catch (Exception e) { return null; }

            case BOOLEAN:
                String v = s.trim().toLowerCase();
                if (v.equals("true")) return true;
                if (v.equals("false")) return false;
                return null;

            case STRING:
                return s;

            default:
                return null;
        }
    }
}
