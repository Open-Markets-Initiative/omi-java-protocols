package omi.finra.trace.btds144a.dfi.v2_1.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalNumberOfTransactionsAffiliateBuyField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalNumberOfTransactionsAffiliateSellField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalNumberOfTransactionsAllSecuritiesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalNumberOfTransactionsCustomerBuyField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalNumberOfTransactionsCustomerSellField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalNumberOfTransactionsInterDealerField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalSecuritiesTradedAffiliateBuyField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalSecuritiesTradedAffiliateSellField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalSecuritiesTradedAllSecuritiesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalSecuritiesTradedCustomerBuyField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalSecuritiesTradedCustomerSellField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalSecuritiesTradedInterDealerField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalVolumeAffiliateBuyField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalVolumeAffiliateSellField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalVolumeAllSecuritiesField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalVolumeCustomerBuyField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalVolumeCustomerSellField;
import omi.finra.trace.btds144a.dfi.v2_1.fields.TotalVolumeInterDealerField;
import omi.finra.trace.btds144a.dfi.v2_1.types.Field;
import omi.finra.trace.btds144a.dfi.v2_1.types.GroupEntry;
import omi.finra.trace.btds144a.dfi.v2_1.types.PrintOptions;

/**
 * The MarketSentimentInformation record a message holds.
 *
 * <p>Market Sentiment Information</p>
 */
public final class MarketSentimentInformation implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 150;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MarketSentimentInformation";

    /**
     * The total number of valid trades reported on the day
     */
    private final TotalNumberOfTransactionsAllSecuritiesField totalNumberOfTransactionsAllSecurities = new TotalNumberOfTransactionsAllSecuritiesField();

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedAllSecuritiesField totalSecuritiesTradedAllSecurities = new TotalSecuritiesTradedAllSecuritiesField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeAllSecuritiesField totalVolumeAllSecurities = new TotalVolumeAllSecuritiesField();

    /**
     * The total number of valid trades reported on the day
     */
    private final TotalNumberOfTransactionsCustomerBuyField totalNumberOfTransactionsCustomerBuy = new TotalNumberOfTransactionsCustomerBuyField();

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedCustomerBuyField totalSecuritiesTradedCustomerBuy = new TotalSecuritiesTradedCustomerBuyField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeCustomerBuyField totalVolumeCustomerBuy = new TotalVolumeCustomerBuyField();

    /**
     * The total number of valid trades reported on the day
     */
    private final TotalNumberOfTransactionsCustomerSellField totalNumberOfTransactionsCustomerSell = new TotalNumberOfTransactionsCustomerSellField();

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedCustomerSellField totalSecuritiesTradedCustomerSell = new TotalSecuritiesTradedCustomerSellField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeCustomerSellField totalVolumeCustomerSell = new TotalVolumeCustomerSellField();

    /**
     * The total number of valid trades reported on the day
     */
    private final TotalNumberOfTransactionsAffiliateBuyField totalNumberOfTransactionsAffiliateBuy = new TotalNumberOfTransactionsAffiliateBuyField();

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedAffiliateBuyField totalSecuritiesTradedAffiliateBuy = new TotalSecuritiesTradedAffiliateBuyField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeAffiliateBuyField totalVolumeAffiliateBuy = new TotalVolumeAffiliateBuyField();

    /**
     * The total number of valid trades reported on the day
     */
    private final TotalNumberOfTransactionsAffiliateSellField totalNumberOfTransactionsAffiliateSell = new TotalNumberOfTransactionsAffiliateSellField();

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedAffiliateSellField totalSecuritiesTradedAffiliateSell = new TotalSecuritiesTradedAffiliateSellField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeAffiliateSellField totalVolumeAffiliateSell = new TotalVolumeAffiliateSellField();

    /**
     * The total number of valid trades reported on the day
     */
    private final TotalNumberOfTransactionsInterDealerField totalNumberOfTransactionsInterDealer = new TotalNumberOfTransactionsInterDealerField();

    /**
     * The total number of issues traded on the day
     */
    private final TotalSecuritiesTradedInterDealerField totalSecuritiesTradedInterDealer = new TotalSecuritiesTradedInterDealerField();

    /**
     * The current day's total traded par value in millions
     */
    private final TotalVolumeInterDealerField totalVolumeInterDealer = new TotalVolumeInterDealerField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(totalNumberOfTransactionsAllSecurities, totalSecuritiesTradedAllSecurities, totalVolumeAllSecurities, totalNumberOfTransactionsCustomerBuy, totalSecuritiesTradedCustomerBuy, totalVolumeCustomerBuy, totalNumberOfTransactionsCustomerSell, totalSecuritiesTradedCustomerSell, totalVolumeCustomerSell, totalNumberOfTransactionsAffiliateBuy, totalSecuritiesTradedAffiliateBuy, totalVolumeAffiliateBuy, totalNumberOfTransactionsAffiliateSell, totalSecuritiesTradedAffiliateSell, totalVolumeAffiliateSell, totalNumberOfTransactionsInterDealer, totalSecuritiesTradedInterDealer, totalVolumeInterDealer);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The total number of valid trades reported on the day
     *
     * @return the TotalNumberOfTransactionsAllSecurities field
     */
    public TotalNumberOfTransactionsAllSecuritiesField totalNumberOfTransactionsAllSecurities() {
        return totalNumberOfTransactionsAllSecurities;
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedAllSecurities field
     */
    public TotalSecuritiesTradedAllSecuritiesField totalSecuritiesTradedAllSecurities() {
        return totalSecuritiesTradedAllSecurities;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeAllSecurities field
     */
    public TotalVolumeAllSecuritiesField totalVolumeAllSecurities() {
        return totalVolumeAllSecurities;
    }

    /**
     * The total number of valid trades reported on the day
     *
     * @return the TotalNumberOfTransactionsCustomerBuy field
     */
    public TotalNumberOfTransactionsCustomerBuyField totalNumberOfTransactionsCustomerBuy() {
        return totalNumberOfTransactionsCustomerBuy;
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedCustomerBuy field
     */
    public TotalSecuritiesTradedCustomerBuyField totalSecuritiesTradedCustomerBuy() {
        return totalSecuritiesTradedCustomerBuy;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeCustomerBuy field
     */
    public TotalVolumeCustomerBuyField totalVolumeCustomerBuy() {
        return totalVolumeCustomerBuy;
    }

    /**
     * The total number of valid trades reported on the day
     *
     * @return the TotalNumberOfTransactionsCustomerSell field
     */
    public TotalNumberOfTransactionsCustomerSellField totalNumberOfTransactionsCustomerSell() {
        return totalNumberOfTransactionsCustomerSell;
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedCustomerSell field
     */
    public TotalSecuritiesTradedCustomerSellField totalSecuritiesTradedCustomerSell() {
        return totalSecuritiesTradedCustomerSell;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeCustomerSell field
     */
    public TotalVolumeCustomerSellField totalVolumeCustomerSell() {
        return totalVolumeCustomerSell;
    }

    /**
     * The total number of valid trades reported on the day
     *
     * @return the TotalNumberOfTransactionsAffiliateBuy field
     */
    public TotalNumberOfTransactionsAffiliateBuyField totalNumberOfTransactionsAffiliateBuy() {
        return totalNumberOfTransactionsAffiliateBuy;
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedAffiliateBuy field
     */
    public TotalSecuritiesTradedAffiliateBuyField totalSecuritiesTradedAffiliateBuy() {
        return totalSecuritiesTradedAffiliateBuy;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeAffiliateBuy field
     */
    public TotalVolumeAffiliateBuyField totalVolumeAffiliateBuy() {
        return totalVolumeAffiliateBuy;
    }

    /**
     * The total number of valid trades reported on the day
     *
     * @return the TotalNumberOfTransactionsAffiliateSell field
     */
    public TotalNumberOfTransactionsAffiliateSellField totalNumberOfTransactionsAffiliateSell() {
        return totalNumberOfTransactionsAffiliateSell;
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedAffiliateSell field
     */
    public TotalSecuritiesTradedAffiliateSellField totalSecuritiesTradedAffiliateSell() {
        return totalSecuritiesTradedAffiliateSell;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeAffiliateSell field
     */
    public TotalVolumeAffiliateSellField totalVolumeAffiliateSell() {
        return totalVolumeAffiliateSell;
    }

    /**
     * The total number of valid trades reported on the day
     *
     * @return the TotalNumberOfTransactionsInterDealer field
     */
    public TotalNumberOfTransactionsInterDealerField totalNumberOfTransactionsInterDealer() {
        return totalNumberOfTransactionsInterDealer;
    }

    /**
     * The total number of issues traded on the day
     *
     * @return the TotalSecuritiesTradedInterDealer field
     */
    public TotalSecuritiesTradedInterDealerField totalSecuritiesTradedInterDealer() {
        return totalSecuritiesTradedInterDealer;
    }

    /**
     * The current day's total traded par value in millions
     *
     * @return the TotalVolumeInterDealer field
     */
    public TotalVolumeInterDealerField totalVolumeInterDealer() {
        return totalVolumeInterDealer;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!totalNumberOfTransactionsAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += TotalNumberOfTransactionsAllSecuritiesField.BYTE_LENGTH;
        if (!totalSecuritiesTradedAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedAllSecuritiesField.BYTE_LENGTH;
        if (!totalVolumeAllSecurities.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeAllSecuritiesField.BYTE_LENGTH;
        if (!totalNumberOfTransactionsCustomerBuy.parse(data, cursor)) {
            return false;
        }
        cursor += TotalNumberOfTransactionsCustomerBuyField.BYTE_LENGTH;
        if (!totalSecuritiesTradedCustomerBuy.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedCustomerBuyField.BYTE_LENGTH;
        if (!totalVolumeCustomerBuy.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeCustomerBuyField.BYTE_LENGTH;
        if (!totalNumberOfTransactionsCustomerSell.parse(data, cursor)) {
            return false;
        }
        cursor += TotalNumberOfTransactionsCustomerSellField.BYTE_LENGTH;
        if (!totalSecuritiesTradedCustomerSell.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedCustomerSellField.BYTE_LENGTH;
        if (!totalVolumeCustomerSell.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeCustomerSellField.BYTE_LENGTH;
        if (!totalNumberOfTransactionsAffiliateBuy.parse(data, cursor)) {
            return false;
        }
        cursor += TotalNumberOfTransactionsAffiliateBuyField.BYTE_LENGTH;
        if (!totalSecuritiesTradedAffiliateBuy.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedAffiliateBuyField.BYTE_LENGTH;
        if (!totalVolumeAffiliateBuy.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeAffiliateBuyField.BYTE_LENGTH;
        if (!totalNumberOfTransactionsAffiliateSell.parse(data, cursor)) {
            return false;
        }
        cursor += TotalNumberOfTransactionsAffiliateSellField.BYTE_LENGTH;
        if (!totalSecuritiesTradedAffiliateSell.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedAffiliateSellField.BYTE_LENGTH;
        if (!totalVolumeAffiliateSell.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeAffiliateSellField.BYTE_LENGTH;
        if (!totalNumberOfTransactionsInterDealer.parse(data, cursor)) {
            return false;
        }
        cursor += TotalNumberOfTransactionsInterDealerField.BYTE_LENGTH;
        if (!totalSecuritiesTradedInterDealer.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSecuritiesTradedInterDealerField.BYTE_LENGTH;
        return totalVolumeInterDealer.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = totalNumberOfTransactionsAllSecurities.encode(data, cursor);
        cursor = totalSecuritiesTradedAllSecurities.encode(data, cursor);
        cursor = totalVolumeAllSecurities.encode(data, cursor);
        cursor = totalNumberOfTransactionsCustomerBuy.encode(data, cursor);
        cursor = totalSecuritiesTradedCustomerBuy.encode(data, cursor);
        cursor = totalVolumeCustomerBuy.encode(data, cursor);
        cursor = totalNumberOfTransactionsCustomerSell.encode(data, cursor);
        cursor = totalSecuritiesTradedCustomerSell.encode(data, cursor);
        cursor = totalVolumeCustomerSell.encode(data, cursor);
        cursor = totalNumberOfTransactionsAffiliateBuy.encode(data, cursor);
        cursor = totalSecuritiesTradedAffiliateBuy.encode(data, cursor);
        cursor = totalVolumeAffiliateBuy.encode(data, cursor);
        cursor = totalNumberOfTransactionsAffiliateSell.encode(data, cursor);
        cursor = totalSecuritiesTradedAffiliateSell.encode(data, cursor);
        cursor = totalVolumeAffiliateSell.encode(data, cursor);
        cursor = totalNumberOfTransactionsInterDealer.encode(data, cursor);
        cursor = totalSecuritiesTradedInterDealer.encode(data, cursor);
        cursor = totalVolumeInterDealer.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "TotalNumberOfTransactionsAllSecurities" -> Optional.of(totalNumberOfTransactionsAllSecurities);
            case "TotalSecuritiesTradedAllSecurities" -> Optional.of(totalSecuritiesTradedAllSecurities);
            case "TotalVolumeAllSecurities" -> Optional.of(totalVolumeAllSecurities);
            case "TotalNumberOfTransactionsCustomerBuy" -> Optional.of(totalNumberOfTransactionsCustomerBuy);
            case "TotalSecuritiesTradedCustomerBuy" -> Optional.of(totalSecuritiesTradedCustomerBuy);
            case "TotalVolumeCustomerBuy" -> Optional.of(totalVolumeCustomerBuy);
            case "TotalNumberOfTransactionsCustomerSell" -> Optional.of(totalNumberOfTransactionsCustomerSell);
            case "TotalSecuritiesTradedCustomerSell" -> Optional.of(totalSecuritiesTradedCustomerSell);
            case "TotalVolumeCustomerSell" -> Optional.of(totalVolumeCustomerSell);
            case "TotalNumberOfTransactionsAffiliateBuy" -> Optional.of(totalNumberOfTransactionsAffiliateBuy);
            case "TotalSecuritiesTradedAffiliateBuy" -> Optional.of(totalSecuritiesTradedAffiliateBuy);
            case "TotalVolumeAffiliateBuy" -> Optional.of(totalVolumeAffiliateBuy);
            case "TotalNumberOfTransactionsAffiliateSell" -> Optional.of(totalNumberOfTransactionsAffiliateSell);
            case "TotalSecuritiesTradedAffiliateSell" -> Optional.of(totalSecuritiesTradedAffiliateSell);
            case "TotalVolumeAffiliateSell" -> Optional.of(totalVolumeAffiliateSell);
            case "TotalNumberOfTransactionsInterDealer" -> Optional.of(totalNumberOfTransactionsInterDealer);
            case "TotalSecuritiesTradedInterDealer" -> Optional.of(totalSecuritiesTradedInterDealer);
            case "TotalVolumeInterDealer" -> Optional.of(totalVolumeInterDealer);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MarketSentimentInformation message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketSentimentInformation message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
