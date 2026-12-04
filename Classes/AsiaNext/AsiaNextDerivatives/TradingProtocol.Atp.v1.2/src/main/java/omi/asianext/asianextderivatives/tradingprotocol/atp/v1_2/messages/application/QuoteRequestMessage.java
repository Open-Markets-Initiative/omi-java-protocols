package omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.MarketMakerCode1Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.MarketMakerCode2Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.MarketMakerCode3Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.MarketMakerCode4Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.MarketMakerCode5Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.QuantityField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.SecurityIdLongField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.SideField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.fields.UserTagField;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Field;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;
import omi.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.PrintOptions;

/**
 * Represents the QuoteRequestMessage message from the TradingProtocol protocol.
 *
 * <p>The Quote Request Message is sent to commence RFQ session.</p>
 */
public final class QuoteRequestMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u001E';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Quote Request Message";

    /**
     * Numeric security identifier
     */
    private final SecurityIdLongField securityIdLong = new SecurityIdLongField();

    /**
     * Number of contracts
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * 1 = Buy Order, 2 = Sell Order
     */
    private final SideField side = new SideField();

    /**
     * Free form tag assigned by trading Member
     */
    private final UserTagField userTag = new UserTagField();

    /**
     * Market Maker code of recipient of Quote Request
     */
    private final MarketMakerCode1Field marketMakerCode1 = new MarketMakerCode1Field();

    /**
     * Market Maker code of recipient of Quote Request
     */
    private final MarketMakerCode2Field marketMakerCode2 = new MarketMakerCode2Field();

    /**
     * Market Maker code of recipient of Quote Request
     */
    private final MarketMakerCode3Field marketMakerCode3 = new MarketMakerCode3Field();

    /**
     * Market Maker code of recipient of Quote Request
     */
    private final MarketMakerCode4Field marketMakerCode4 = new MarketMakerCode4Field();

    /**
     * Market Maker code of recipient of Quote Request
     */
    private final MarketMakerCode5Field marketMakerCode5 = new MarketMakerCode5Field();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(securityIdLong, quantity, side, userTag, marketMakerCode1, marketMakerCode2, marketMakerCode3, marketMakerCode4, marketMakerCode5);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Numeric security identifier
     *
     * @return the SecurityIdLong field
     */
    public SecurityIdLongField securityIdLong() {
        return securityIdLong;
    }

    /**
     * Number of contracts
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * 1 = Buy Order, 2 = Sell Order
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Free form tag assigned by trading Member
     *
     * @return the UserTag field
     */
    public UserTagField userTag() {
        return userTag;
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * @return the MarketMakerCode1 field
     */
    public MarketMakerCode1Field marketMakerCode1() {
        return marketMakerCode1;
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * @return the MarketMakerCode2 field
     */
    public MarketMakerCode2Field marketMakerCode2() {
        return marketMakerCode2;
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * @return the MarketMakerCode3 field
     */
    public MarketMakerCode3Field marketMakerCode3() {
        return marketMakerCode3;
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * @return the MarketMakerCode4 field
     */
    public MarketMakerCode4Field marketMakerCode4() {
        return marketMakerCode4;
    }

    /**
     * Market Maker code of recipient of Quote Request
     *
     * @return the MarketMakerCode5 field
     */
    public MarketMakerCode5Field marketMakerCode5() {
        return marketMakerCode5;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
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
        if (!securityIdLong.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdLongField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!userTag.parse(data, cursor)) {
            return false;
        }
        cursor += UserTagField.BYTE_LENGTH;
        if (!marketMakerCode1.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakerCode1Field.BYTE_LENGTH;
        if (!marketMakerCode2.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakerCode2Field.BYTE_LENGTH;
        if (!marketMakerCode3.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakerCode3Field.BYTE_LENGTH;
        if (!marketMakerCode4.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakerCode4Field.BYTE_LENGTH;
        return marketMakerCode5.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = securityIdLong.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = userTag.encode(data, cursor);
        cursor = marketMakerCode1.encode(data, cursor);
        cursor = marketMakerCode2.encode(data, cursor);
        cursor = marketMakerCode3.encode(data, cursor);
        cursor = marketMakerCode4.encode(data, cursor);
        cursor = marketMakerCode5.encode(data, cursor);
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
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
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
            case "SecurityIdLong" -> Optional.of(securityIdLong);
            case "Quantity" -> Optional.of(quantity);
            case "Side" -> Optional.of(side);
            case "UserTag" -> Optional.of(userTag);
            case "MarketMakerCode1" -> Optional.of(marketMakerCode1);
            case "MarketMakerCode2" -> Optional.of(marketMakerCode2);
            case "MarketMakerCode3" -> Optional.of(marketMakerCode3);
            case "MarketMakerCode4" -> Optional.of(marketMakerCode4);
            case "MarketMakerCode5" -> Optional.of(marketMakerCode5);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof QuoteRequestMessage message)) {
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
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof QuoteRequestMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
