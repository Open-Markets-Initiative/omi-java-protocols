package omi.flyweights.lme.lmeselect.warehousestocksnapshot.lmesource.v4_18.groups;

import omi.flyweights.lme.lmeselect.warehousestocksnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.warehousestocksnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.warehousestocksnapshot.lmesource.v4_18.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Stock Records.
 *
 * <p>
 * One warehouse stock movement record. The specification's length formula names the repeat NoOfRecords, a field no table of this message declares; RecordCount is the count it gives, as the number of repeating records in this message
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class StockRecordsEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #productCode()} starts, from the entry's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 0;

    /**
     * Where {@link #location()} starts, from the entry's start.
     */
    public static final int LOCATION_OFFSET = 2;

    /**
     * Where {@link #gradeCode()} starts, from the entry's start.
     */
    public static final int GRADE_CODE_OFFSET = 6;

    /**
     * Where {@link #stockStatus()} starts, from the entry's start.
     */
    public static final int STOCK_STATUS_OFFSET = 10;

    /**
     * Where {@link #stockQuantity()} starts, from the entry's start.
     */
    public static final int STOCK_QUANTITY_OFFSET = 13;

    private final TextView productCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView locationView = new TextView(4, (byte) ' ', false, true);

    private final TextView gradeCodeView = new TextView(4, (byte) ' ', false, true);

    private final TextView stockStatusView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public StockRecordsEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Product code. This identifies the commodity.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * Product code. This identifies the commodity.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long productCodeRaw() {
        return (Codec.getShortBE(buffer, offset + PRODUCT_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * Location where the commodity exists, as a four character code. Space if ReportLevel is Summary or Grade.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView location() {
        return locationView.wrap(buffer, offset + LOCATION_OFFSET);
    }

    /**
     * Location where the commodity exists, as a four character code. Space if ReportLevel is Summary or Grade.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locationRaw() {
        return (Codec.getIntBE(buffer, offset + LOCATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Grade of the commodity. Space if ReportLevel is Summary or Location.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView gradeCode() {
        return gradeCodeView.wrap(buffer, offset + GRADE_CODE_OFFSET);
    }

    /**
     * Grade of the commodity. Space if ReportLevel is Summary or Location.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long gradeCodeRaw() {
        return (Codec.getIntBE(buffer, offset + GRADE_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Stock status.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockStatus() {
        return stockStatusView.wrap(buffer, offset + STOCK_STATUS_OFFSET);
    }

    /**
     * Stock status.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockStatusRaw() {
        return Codec.getUnsigned3BE(buffer, offset + STOCK_STATUS_OFFSET);
    }

    /**
     * Stock quantity.
     *
     * @return the value
     */
    public int stockQuantity() {
        return Codec.getIntLE(buffer, offset + STOCK_QUANTITY_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("productCode=").append(productCode());
        builder.append(", location=").append(location());
        builder.append(", gradeCode=").append(gradeCode());
        builder.append(", stockStatus=").append(stockStatus());
        builder.append(", stockQuantity=").append(stockQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
