package omi.ice.icefutures.bgw.sbe.v7_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.ClOrdIdField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.MarketTypeIDOptionalField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.MassCancelRequestTypeField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.OnBehalfOfSubIDOptionalField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.OrdTypeOptionalField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.OriginatorUserIdField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.PriceOptionalField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.SideOptionalField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.SymbolOptionalField;
import omi.ice.icefutures.bgw.sbe.v7_0.fields.TimeInForceOptionalField;
import omi.ice.icefutures.bgw.sbe.v7_0.types.Field;
import omi.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.ice.icefutures.bgw.sbe.v7_0.types.PrintOptions;

/**
 * Represents the OrderMassCancelRequestMessage message from the Bgw protocol.
 *
 * <p>OrderMassCancelRequestMessage</p>
 */
public final class OrderMassCancelRequestMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 89;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Mass Cancel Request Message";

    /**
     * originatorUserID
     */
    private final OriginatorUserIdField originatorUserId = new OriginatorUserIdField();

    /**
     * ordType
     */
    private final OrdTypeOptionalField ordTypeOptional = new OrdTypeOptionalField();

    /**
     * side
     */
    private final SideOptionalField sideOptional = new SideOptionalField();

    /**
     * symbol
     */
    private final SymbolOptionalField symbolOptional = new SymbolOptionalField();

    /**
     * clOrdID
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * marketTypeID
     */
    private final MarketTypeIDOptionalField marketTypeIDOptional = new MarketTypeIDOptionalField();

    /**
     * price
     */
    private final PriceOptionalField priceOptional = new PriceOptionalField();

    /**
     * massCancelRequestType
     */
    private final MassCancelRequestTypeField massCancelRequestType = new MassCancelRequestTypeField();

    /**
     * timeInForce
     */
    private final TimeInForceOptionalField timeInForceOptional = new TimeInForceOptionalField();

    /**
     * onBehalfOfSubID
     */
    private final OnBehalfOfSubIDOptionalField onBehalfOfSubIDOptional = new OnBehalfOfSubIDOptionalField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(originatorUserId, ordTypeOptional, sideOptional, symbolOptional, clOrdId, marketTypeIDOptional, priceOptional, massCancelRequestType, timeInForceOptional, onBehalfOfSubIDOptional);

    private byte[] buffer;

    private boolean decoded;

    /**
     * originatorUserID
     *
     * @return the OriginatorUserId field
     */
    public OriginatorUserIdField originatorUserId() {
        return originatorUserId;
    }

    /**
     * ordType
     *
     * @return the OrdTypeOptional field
     */
    public OrdTypeOptionalField ordTypeOptional() {
        return ordTypeOptional;
    }

    /**
     * side
     *
     * @return the SideOptional field
     */
    public SideOptionalField sideOptional() {
        return sideOptional;
    }

    /**
     * symbol
     *
     * @return the SymbolOptional field
     */
    public SymbolOptionalField symbolOptional() {
        return symbolOptional;
    }

    /**
     * clOrdID
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * marketTypeID
     *
     * @return the MarketTypeIDOptional field
     */
    public MarketTypeIDOptionalField marketTypeIDOptional() {
        return marketTypeIDOptional;
    }

    /**
     * price
     *
     * @return the PriceOptional field
     */
    public PriceOptionalField priceOptional() {
        return priceOptional;
    }

    /**
     * massCancelRequestType
     *
     * @return the MassCancelRequestType field
     */
    public MassCancelRequestTypeField massCancelRequestType() {
        return massCancelRequestType;
    }

    /**
     * timeInForce
     *
     * @return the TimeInForceOptional field
     */
    public TimeInForceOptionalField timeInForceOptional() {
        return timeInForceOptional;
    }

    /**
     * onBehalfOfSubID
     *
     * @return the OnBehalfOfSubIDOptional field
     */
    public OnBehalfOfSubIDOptionalField onBehalfOfSubIDOptional() {
        return onBehalfOfSubIDOptional;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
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
        if (!originatorUserId.parse(data, cursor)) {
            return false;
        }
        cursor += OriginatorUserIdField.BYTE_LENGTH;
        if (!ordTypeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += OrdTypeOptionalField.BYTE_LENGTH;
        if (!sideOptional.parse(data, cursor)) {
            return false;
        }
        cursor += SideOptionalField.BYTE_LENGTH;
        if (!symbolOptional.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolOptionalField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!marketTypeIDOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MarketTypeIDOptionalField.BYTE_LENGTH;
        if (!priceOptional.parse(data, cursor)) {
            return false;
        }
        cursor += PriceOptionalField.BYTE_LENGTH;
        if (!massCancelRequestType.parse(data, cursor)) {
            return false;
        }
        cursor += MassCancelRequestTypeField.BYTE_LENGTH;
        if (!timeInForceOptional.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceOptionalField.BYTE_LENGTH;
        return onBehalfOfSubIDOptional.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = originatorUserId.encode(data, cursor);
        cursor = ordTypeOptional.encode(data, cursor);
        cursor = sideOptional.encode(data, cursor);
        cursor = symbolOptional.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = marketTypeIDOptional.encode(data, cursor);
        cursor = priceOptional.encode(data, cursor);
        cursor = massCancelRequestType.encode(data, cursor);
        cursor = timeInForceOptional.encode(data, cursor);
        cursor = onBehalfOfSubIDOptional.encode(data, cursor);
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
            case "OriginatorUserId" -> Optional.of(originatorUserId);
            case "OrdTypeOptional" -> Optional.of(ordTypeOptional);
            case "SideOptional" -> Optional.of(sideOptional);
            case "SymbolOptional" -> Optional.of(symbolOptional);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "MarketTypeIDOptional" -> Optional.of(marketTypeIDOptional);
            case "PriceOptional" -> Optional.of(priceOptional);
            case "MassCancelRequestType" -> Optional.of(massCancelRequestType);
            case "TimeInForceOptional" -> Optional.of(timeInForceOptional);
            case "OnBehalfOfSubIDOptional" -> Optional.of(onBehalfOfSubIDOptional);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderMassCancelRequestMessage message)) {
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
        if (!(other instanceof OrderMassCancelRequestMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
