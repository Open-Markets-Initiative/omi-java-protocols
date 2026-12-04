package omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.BuySideOrderQuantityField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.BuySideOriginalClOrdIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.ClientOrderIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.CrossIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.CrossTypeField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.MtfCommonSymbolField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.OriginalCrossIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SellSideOrderQuantityField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.fields.SellSideOriginalClOrdIdField;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Field;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.Message;
import omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.types.PrintOptions;

/**
 * Represents the CrossBtfCancelRequestMessage message from the NativeTradingGateway protocol.
 *
 * <p>Allows the client to cancel a Committed BTF pre-arranged Trade.</p>
 */
public final class CrossBtfCancelRequestMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'H';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 125;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Cross Btf Cancel Request Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 65, 4, 93, 4 };

    /**
     * An identifier of the BTF pre-arranged Trade.
     */
    private final CrossIdField crossId = new CrossIdField();

    /**
     * Cross ID of the BTF being cancelled.
     */
    private final OriginalCrossIdField originalCrossId = new OriginalCrossIdField();

    /**
     * The type of the BTF pre-arranged Trade.
     */
    private final CrossTypeField crossType = new CrossTypeField();

    /**
     * The Buy Side ClOrdID of the BTF pre-arranged Trade to be cancelled.
     */
    private final BuySideOriginalClOrdIdField buySideOriginalClOrdId = new BuySideOriginalClOrdIdField();

    /**
     * Total quantity of the BTF pre-arranged Trade.
     */
    private final BuySideOrderQuantityField buySideOrderQuantity = new BuySideOrderQuantityField();

    /**
     * The Sell Side ClOrdID of the BTF pre-arranged Trade to be cancelled.
     */
    private final SellSideOriginalClOrdIdField sellSideOriginalClOrdId = new SellSideOriginalClOrdIdField();

    /**
     * Total quantity of the BTF pre-arranged Trade.
     */
    private final SellSideOrderQuantityField sellSideOrderQuantity = new SellSideOrderQuantityField();

    /**
     * MTF Common Symbol of the instrument.
     */
    private final MtfCommonSymbolField mtfCommonSymbol = new MtfCommonSymbolField();

    /**
     * Participant specified identifier of the rejected message if it is available.
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(crossId, originalCrossId, crossType, buySideOriginalClOrdId, buySideOrderQuantity, sellSideOriginalClOrdId, sellSideOrderQuantity, mtfCommonSymbol, clientOrderId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * An identifier of the BTF pre-arranged Trade.
     *
     * @return the CrossId field
     */
    public CrossIdField crossId() {
        return crossId;
    }

    /**
     * Cross ID of the BTF being cancelled.
     *
     * @return the OriginalCrossId field
     */
    public OriginalCrossIdField originalCrossId() {
        return originalCrossId;
    }

    /**
     * The type of the BTF pre-arranged Trade.
     *
     * @return the CrossType field
     */
    public CrossTypeField crossType() {
        return crossType;
    }

    /**
     * The Buy Side ClOrdID of the BTF pre-arranged Trade to be cancelled.
     *
     * @return the BuySideOriginalClOrdId field
     */
    public BuySideOriginalClOrdIdField buySideOriginalClOrdId() {
        return buySideOriginalClOrdId;
    }

    /**
     * Total quantity of the BTF pre-arranged Trade.
     *
     * @return the BuySideOrderQuantity field
     */
    public BuySideOrderQuantityField buySideOrderQuantity() {
        return buySideOrderQuantity;
    }

    /**
     * The Sell Side ClOrdID of the BTF pre-arranged Trade to be cancelled.
     *
     * @return the SellSideOriginalClOrdId field
     */
    public SellSideOriginalClOrdIdField sellSideOriginalClOrdId() {
        return sellSideOriginalClOrdId;
    }

    /**
     * Total quantity of the BTF pre-arranged Trade.
     *
     * @return the SellSideOrderQuantity field
     */
    public SellSideOrderQuantityField sellSideOrderQuantity() {
        return sellSideOrderQuantity;
    }

    /**
     * MTF Common Symbol of the instrument.
     *
     * @return the MtfCommonSymbol field
     */
    public MtfCommonSymbolField mtfCommonSymbol() {
        return mtfCommonSymbol;
    }

    /**
     * Participant specified identifier of the rejected message if it is available.
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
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
        return PADDING.clone();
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
        if (!crossId.parse(data, cursor)) {
            return false;
        }
        cursor += CrossIdField.BYTE_LENGTH;
        if (!originalCrossId.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalCrossIdField.BYTE_LENGTH;
        if (!crossType.parse(data, cursor)) {
            return false;
        }
        cursor += CrossTypeField.BYTE_LENGTH;
        if (!buySideOriginalClOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideOriginalClOrdIdField.BYTE_LENGTH;
        if (!buySideOrderQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideOrderQuantityField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!sellSideOriginalClOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideOriginalClOrdIdField.BYTE_LENGTH;
        if (!sellSideOrderQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideOrderQuantityField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!mtfCommonSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += MtfCommonSymbolField.BYTE_LENGTH;
        return clientOrderId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = crossId.encode(data, cursor);
        cursor = originalCrossId.encode(data, cursor);
        cursor = crossType.encode(data, cursor);
        cursor = buySideOriginalClOrdId.encode(data, cursor);
        cursor = buySideOrderQuantity.encode(data, cursor);
        if (buffer != null && buffer.length >= 69) {
            System.arraycopy(buffer, 65, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = sellSideOriginalClOrdId.encode(data, cursor);
        cursor = sellSideOrderQuantity.encode(data, cursor);
        if (buffer != null && buffer.length >= 97) {
            System.arraycopy(buffer, 93, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = mtfCommonSymbol.encode(data, cursor);
        cursor = clientOrderId.encode(data, cursor);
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
            case "CrossId" -> Optional.of(crossId);
            case "OriginalCrossId" -> Optional.of(originalCrossId);
            case "CrossType" -> Optional.of(crossType);
            case "BuySideOriginalClOrdId" -> Optional.of(buySideOriginalClOrdId);
            case "BuySideOrderQuantity" -> Optional.of(buySideOrderQuantity);
            case "SellSideOriginalClOrdId" -> Optional.of(sellSideOriginalClOrdId);
            case "SellSideOrderQuantity" -> Optional.of(sellSideOrderQuantity);
            case "MtfCommonSymbol" -> Optional.of(mtfCommonSymbol);
            case "ClientOrderId" -> Optional.of(clientOrderId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CrossBtfCancelRequestMessage message)) {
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
        if (!(other instanceof CrossBtfCancelRequestMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
