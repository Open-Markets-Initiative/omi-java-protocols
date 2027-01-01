package omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.AuctionNumberField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.AuctionPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.AuctionQtyField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.AuctionStatusField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.BestBuyPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.BestSellPriceField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.InitiatorTypeField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.SettlementPeriodField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.TokenField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.TotalBuyQtyField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.TotalSellQtyField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Field;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.GroupEntry;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.PrintOptions;

/**
 * The StAuctionInqInfo record a message holds.
 *
 * <p>ST_AUCTION_INQ_INFO</p>
 */
public final class StAuctionInqInfo implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "StAuctionInqInfo";

    /**
     * Token number of the security being updated.
     */
    private final TokenField token = new TokenField();

    /**
     * Auction number.
     */
    private final AuctionNumberField auctionNumber = new AuctionNumberField();

    /**
     * Status of the auction.
     */
    private final AuctionStatusField auctionStatus = new AuctionStatusField();

    /**
     * Whether the auction is initiated by trader or control.
     */
    private final InitiatorTypeField initiatorType = new InitiatorTypeField();

    /**
     * Total buy quantity for the auction.
     */
    private final TotalBuyQtyField totalBuyQty = new TotalBuyQtyField();

    /**
     * Best buy price, the highest price for a buy auction.
     */
    private final BestBuyPriceField bestBuyPrice = new BestBuyPriceField();

    /**
     * Total sell quantity for the auction.
     */
    private final TotalSellQtyField totalSellQty = new TotalSellQtyField();

    /**
     * Best sell price, the lowest price for a sell auction.
     */
    private final BestSellPriceField bestSellPrice = new BestSellPriceField();

    /**
     * Price at which the auction trade has taken place.
     */
    private final AuctionPriceField auctionPrice = new AuctionPriceField();

    /**
     * Quantity of securities that have been auctioned.
     */
    private final AuctionQtyField auctionQty = new AuctionQtyField();

    /**
     * Period by which settlement between the parties should take place.
     */
    private final SettlementPeriodField settlementPeriod = new SettlementPeriodField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, auctionNumber, auctionStatus, initiatorType, totalBuyQty, bestBuyPrice, totalSellQty, bestSellPrice, auctionPrice, auctionQty, settlementPeriod);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token number of the security being updated.
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Auction number.
     *
     * @return the AuctionNumber field
     */
    public AuctionNumberField auctionNumber() {
        return auctionNumber;
    }

    /**
     * Status of the auction.
     *
     * @return the AuctionStatus field
     */
    public AuctionStatusField auctionStatus() {
        return auctionStatus;
    }

    /**
     * Whether the auction is initiated by trader or control.
     *
     * @return the InitiatorType field
     */
    public InitiatorTypeField initiatorType() {
        return initiatorType;
    }

    /**
     * Total buy quantity for the auction.
     *
     * @return the TotalBuyQty field
     */
    public TotalBuyQtyField totalBuyQty() {
        return totalBuyQty;
    }

    /**
     * Best buy price, the highest price for a buy auction.
     *
     * @return the BestBuyPrice field
     */
    public BestBuyPriceField bestBuyPrice() {
        return bestBuyPrice;
    }

    /**
     * Total sell quantity for the auction.
     *
     * @return the TotalSellQty field
     */
    public TotalSellQtyField totalSellQty() {
        return totalSellQty;
    }

    /**
     * Best sell price, the lowest price for a sell auction.
     *
     * @return the BestSellPrice field
     */
    public BestSellPriceField bestSellPrice() {
        return bestSellPrice;
    }

    /**
     * Price at which the auction trade has taken place.
     *
     * @return the AuctionPrice field
     */
    public AuctionPriceField auctionPrice() {
        return auctionPrice;
    }

    /**
     * Quantity of securities that have been auctioned.
     *
     * @return the AuctionQty field
     */
    public AuctionQtyField auctionQty() {
        return auctionQty;
    }

    /**
     * Period by which settlement between the parties should take place.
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
        if (!totalBuyQty.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBuyQtyField.BYTE_LENGTH;
        if (!bestBuyPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BestBuyPriceField.BYTE_LENGTH;
        if (!totalSellQty.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSellQtyField.BYTE_LENGTH;
        if (!bestSellPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BestSellPriceField.BYTE_LENGTH;
        if (!auctionPrice.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionPriceField.BYTE_LENGTH;
        if (!auctionQty.parse(data, cursor)) {
            return false;
        }
        cursor += AuctionQtyField.BYTE_LENGTH;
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
        cursor = totalBuyQty.encode(data, cursor);
        cursor = bestBuyPrice.encode(data, cursor);
        cursor = totalSellQty.encode(data, cursor);
        cursor = bestSellPrice.encode(data, cursor);
        cursor = auctionPrice.encode(data, cursor);
        cursor = auctionQty.encode(data, cursor);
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
            case "TotalBuyQty" -> Optional.of(totalBuyQty);
            case "BestBuyPrice" -> Optional.of(bestBuyPrice);
            case "TotalSellQty" -> Optional.of(totalSellQty);
            case "BestSellPrice" -> Optional.of(bestSellPrice);
            case "AuctionPrice" -> Optional.of(auctionPrice);
            case "AuctionQty" -> Optional.of(auctionQty);
            case "SettlementPeriod" -> Optional.of(settlementPeriod);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof StAuctionInqInfo message)) {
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
        if (!(other instanceof StAuctionInqInfo message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
