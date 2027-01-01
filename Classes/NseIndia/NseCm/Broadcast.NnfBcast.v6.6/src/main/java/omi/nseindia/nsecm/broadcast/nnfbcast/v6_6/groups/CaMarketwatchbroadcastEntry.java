package omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.BuyPriceField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.BuyVolumeField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.LastTradePriceField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.LastTradeTimeField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.MboMbpIndicatorField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.MktTypeField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.SellPriceField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.SellVolumeField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.fields.TokenField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.types.Field;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.types.GroupEntry;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.types.PrintOptions;

/**
 * One entry of the CaMarketwatchbroadcast repeating group.
 *
 * <p>CA_MARKETWATCHBROADCAST</p>
 */
public final class CaMarketwatchbroadcastEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "CaMarketwatchbroadcast";

    /**
     * Token number of the security being updated.
     */
    private final TokenField token = new TokenField();

    /**
     * Market type, five for Call Auction 1 and six for Call Auction 2.
     */
    private final MktTypeField mktType = new MktTypeField();

    /**
     * Flags indicating buy, sell and whether the latest trade is less or greater than the previous one
     */
    private final MboMbpIndicatorField mboMbpIndicator = new MboMbpIndicatorField();

    /**
     * Quantity of the best buy order.
     */
    private final BuyVolumeField buyVolume = new BuyVolumeField();

    /**
     * Price of the best buy order.
     */
    private final BuyPriceField buyPrice = new BuyPriceField();

    /**
     * Quantity of the best sell order.
     */
    private final SellVolumeField sellVolume = new SellVolumeField();

    /**
     * Price of the best sell order.
     */
    private final SellPriceField sellPrice = new SellPriceField();

    /**
     * Latest trade price of the security.
     */
    private final LastTradePriceField lastTradePrice = new LastTradePriceField();

    /**
     * Time when the last trade took place in the security.
     */
    private final LastTradeTimeField lastTradeTime = new LastTradeTimeField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, mktType, mboMbpIndicator, buyVolume, buyPrice, sellVolume, sellPrice, lastTradePrice, lastTradeTime);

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
     * Market type, five for Call Auction 1 and six for Call Auction 2.
     *
     * @return the MktType field
     */
    public MktTypeField mktType() {
        return mktType;
    }

    /**
     * Flags indicating buy, sell and whether the latest trade is less or greater than the previous one
     *
     * @return the MboMbpIndicator field
     */
    public MboMbpIndicatorField mboMbpIndicator() {
        return mboMbpIndicator;
    }

    /**
     * Quantity of the best buy order.
     *
     * @return the BuyVolume field
     */
    public BuyVolumeField buyVolume() {
        return buyVolume;
    }

    /**
     * Price of the best buy order.
     *
     * @return the BuyPrice field
     */
    public BuyPriceField buyPrice() {
        return buyPrice;
    }

    /**
     * Quantity of the best sell order.
     *
     * @return the SellVolume field
     */
    public SellVolumeField sellVolume() {
        return sellVolume;
    }

    /**
     * Price of the best sell order.
     *
     * @return the SellPrice field
     */
    public SellPriceField sellPrice() {
        return sellPrice;
    }

    /**
     * Latest trade price of the security.
     *
     * @return the LastTradePrice field
     */
    public LastTradePriceField lastTradePrice() {
        return lastTradePrice;
    }

    /**
     * Time when the last trade took place in the security.
     *
     * @return the LastTradeTime field
     */
    public LastTradeTimeField lastTradeTime() {
        return lastTradeTime;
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
        if (!mktType.parse(data, cursor)) {
            return false;
        }
        cursor += MktTypeField.BYTE_LENGTH;
        if (!mboMbpIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += MboMbpIndicatorField.BYTE_LENGTH;
        if (!buyVolume.parse(data, cursor)) {
            return false;
        }
        cursor += BuyVolumeField.BYTE_LENGTH;
        if (!buyPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BuyPriceField.BYTE_LENGTH;
        if (!sellVolume.parse(data, cursor)) {
            return false;
        }
        cursor += SellVolumeField.BYTE_LENGTH;
        if (!sellPrice.parse(data, cursor)) {
            return false;
        }
        cursor += SellPriceField.BYTE_LENGTH;
        if (!lastTradePrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradePriceField.BYTE_LENGTH;
        return lastTradeTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = mktType.encode(data, cursor);
        cursor = mboMbpIndicator.encode(data, cursor);
        cursor = buyVolume.encode(data, cursor);
        cursor = buyPrice.encode(data, cursor);
        cursor = sellVolume.encode(data, cursor);
        cursor = sellPrice.encode(data, cursor);
        cursor = lastTradePrice.encode(data, cursor);
        cursor = lastTradeTime.encode(data, cursor);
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
            case "MktType" -> Optional.of(mktType);
            case "MboMbpIndicator" -> Optional.of(mboMbpIndicator);
            case "BuyVolume" -> Optional.of(buyVolume);
            case "BuyPrice" -> Optional.of(buyPrice);
            case "SellVolume" -> Optional.of(sellVolume);
            case "SellPrice" -> Optional.of(sellPrice);
            case "LastTradePrice" -> Optional.of(lastTradePrice);
            case "LastTradeTime" -> Optional.of(lastTradeTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof CaMarketwatchbroadcastEntry message)) {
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
        if (!(other instanceof CaMarketwatchbroadcastEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
