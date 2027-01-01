package omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.AuctioinPriceField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.AuctionNumberField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.AuctionQuantityField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.AuctionStatusField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.BestBuyPriceField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.BestSellPriceField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.InitiatorTypeField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.SettlementPeriodField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.TokenField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.TotalBuyField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.fields.TotalSellField;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Field;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.GroupEntry;
import omi.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.PrintOptions;

/**
 * One entry of the Inquirydata repeating group.
 *
 * <p>INQUIRYDATA</p>
 */
public final class InquirydataEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "Inquirydata";

    /**
     * This field contains the token number of the security being updated
     */
    private final TokenField token = new TokenField();

    /**
     * Auction number is available when initiation of auction is broadcast (Auction Status Change Broadcast)
     */
    private final AuctionNumberField auctionNumber = new AuctionNumberField();

    /**
     * Status of the auction
     */
    private final AuctionStatusField auctionStatus = new AuctionStatusField();

    /**
     * Whether the auction was initiated by control or by a trader
     */
    private final InitiatorTypeField initiatorType = new InitiatorTypeField();

    /**
     * Total buy quantity in the auction
     */
    private final TotalBuyField totalBuy = new TotalBuyField();

    /**
     * Best buy price in the auction, in paise
     */
    private final BestBuyPriceField bestBuyPrice = new BestBuyPriceField();

    /**
     * Total sell quantity in the auction
     */
    private final TotalSellField totalSell = new TotalSellField();

    /**
     * Best sell price in the auction, in paise
     */
    private final BestSellPriceField bestSellPrice = new BestSellPriceField();

    /**
     * Price at which the auction matched, in paise, which the document spells AuctioinPrice
     */
    private final AuctioinPriceField auctioinPrice = new AuctioinPriceField();

    /**
     * Quantity the auction matched
     */
    private final AuctionQuantityField auctionQuantity = new AuctionQuantityField();

    /**
     * Settlement period of the security
     */
    private final SettlementPeriodField settlementPeriod = new SettlementPeriodField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, auctionNumber, auctionStatus, initiatorType, totalBuy, bestBuyPrice, totalSell, bestSellPrice, auctioinPrice, auctionQuantity, settlementPeriod);

    private byte[] buffer;

    private boolean decoded;

    /**
     * This field contains the token number of the security being updated
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Auction number is available when initiation of auction is broadcast (Auction Status Change Broadcast)
     *
     * @return the AuctionNumber field
     */
    public AuctionNumberField auctionNumber() {
        return auctionNumber;
    }

    /**
     * Status of the auction
     *
     * @return the AuctionStatus field
     */
    public AuctionStatusField auctionStatus() {
        return auctionStatus;
    }

    /**
     * Whether the auction was initiated by control or by a trader
     *
     * @return the InitiatorType field
     */
    public InitiatorTypeField initiatorType() {
        return initiatorType;
    }

    /**
     * Total buy quantity in the auction
     *
     * @return the TotalBuy field
     */
    public TotalBuyField totalBuy() {
        return totalBuy;
    }

    /**
     * Best buy price in the auction, in paise
     *
     * @return the BestBuyPrice field
     */
    public BestBuyPriceField bestBuyPrice() {
        return bestBuyPrice;
    }

    /**
     * Total sell quantity in the auction
     *
     * @return the TotalSell field
     */
    public TotalSellField totalSell() {
        return totalSell;
    }

    /**
     * Best sell price in the auction, in paise
     *
     * @return the BestSellPrice field
     */
    public BestSellPriceField bestSellPrice() {
        return bestSellPrice;
    }

    /**
     * Price at which the auction matched, in paise, which the document spells AuctioinPrice
     *
     * @return the AuctioinPrice field
     */
    public AuctioinPriceField auctioinPrice() {
        return auctioinPrice;
    }

    /**
     * Quantity the auction matched
     *
     * @return the AuctionQuantity field
     */
    public AuctionQuantityField auctionQuantity() {
        return auctionQuantity;
    }

    /**
     * Settlement period of the security
     *
     * @return the SettlementPeriod field
     */
    public SettlementPeriodField settlementPeriod() {
        return settlementPeriod;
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
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!auctionNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionNumberField.BYTE_LENGTH;
        if (!auctionStatus.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionStatusField.BYTE_LENGTH;
        if (!initiatorType.parse(data, cursor)) {
            return false;
        }
        cursor += InitiatorTypeField.BYTE_LENGTH;
        if (!totalBuy.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBuyField.BYTE_LENGTH;
        if (!bestBuyPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BestBuyPriceField.BYTE_LENGTH;
        if (!totalSell.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSellField.BYTE_LENGTH;
        if (!bestSellPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BestSellPriceField.BYTE_LENGTH;
        if (!auctioinPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AuctioinPriceField.BYTE_LENGTH;
        if (!auctionQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionQuantityField.BYTE_LENGTH;
        return settlementPeriod.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = auctionNumber.encode(data, cursor);
        cursor = auctionStatus.encode(data, cursor);
        cursor = initiatorType.encode(data, cursor);
        cursor = totalBuy.encode(data, cursor);
        cursor = bestBuyPrice.encode(data, cursor);
        cursor = totalSell.encode(data, cursor);
        cursor = bestSellPrice.encode(data, cursor);
        cursor = auctioinPrice.encode(data, cursor);
        cursor = auctionQuantity.encode(data, cursor);
        cursor = settlementPeriod.encode(data, cursor);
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
            case "Token" -> Optional.of(token);
            case "AuctionNumber" -> Optional.of(auctionNumber);
            case "AuctionStatus" -> Optional.of(auctionStatus);
            case "InitiatorType" -> Optional.of(initiatorType);
            case "TotalBuy" -> Optional.of(totalBuy);
            case "BestBuyPrice" -> Optional.of(bestBuyPrice);
            case "TotalSell" -> Optional.of(totalSell);
            case "BestSellPrice" -> Optional.of(bestSellPrice);
            case "AuctioinPrice" -> Optional.of(auctioinPrice);
            case "AuctionQuantity" -> Optional.of(auctionQuantity);
            case "SettlementPeriod" -> Optional.of(settlementPeriod);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof InquirydataEntry message)) {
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
        if (!(other instanceof InquirydataEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
