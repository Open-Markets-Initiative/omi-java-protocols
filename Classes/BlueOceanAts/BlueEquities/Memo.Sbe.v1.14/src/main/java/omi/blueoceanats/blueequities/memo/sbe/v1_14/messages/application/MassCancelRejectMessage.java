package omi.blueoceanats.blueequities.memo.sbe.v1_14.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.fields.CancelGroupIdField;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.fields.ClordidField;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.fields.HigherThanPriceField;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.fields.LowerThanPriceField;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.fields.MassCancelRejectReasonField;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.fields.SendingTimeField;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.fields.SideOptionalField;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.fields.SymbolField;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.fields.SymbolSfxField;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.types.Field;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.types.Message;
import omi.blueoceanats.blueequities.memo.sbe.v1_14.types.PrintOptions;

/**
 * Represents the MassCancelRejectMessage message from the Memo protocol.
 *
 * <p>A mass cancel request cannot be honored as sent</p>
 */
public final class MassCancelRejectMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u0014';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Mass Cancel Reject Message";

    /**
     * The time the message was sent, nanoseconds since the unix epoch
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * Unique identifier of the order as assigned by the client, unique within a single trading day
     */
    private final ClordidField clordid = new ClordidField();

    /**
     * Cms symbol tradable instrument
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Cms symbol suffix, additional information about the security such as preferred or warrants
     */
    private final SymbolSfxField symbolSfx = new SymbolSfxField();

    /**
     * Side of order; null when side is not used as a cancel filter
     */
    private final SideOptionalField sideOptional = new SideOptionalField();

    /**
     * Mass cancel filter including any order with a lower or equal limit price; usable only with a specific symbol
     */
    private final LowerThanPriceField lowerThanPrice = new LowerThanPriceField();

    /**
     * Mass cancel filter including any order with a higher or equal limit price; usable only with a specific symbol
     */
    private final HigherThanPriceField higherThanPrice = new HigherThanPriceField();

    /**
     * Unique identifier of a custom cancel group
     */
    private final CancelGroupIdField cancelGroupId = new CancelGroupIdField();

    /**
     * Code identifying the reason a mass cancellation request was rejected
     */
    private final MassCancelRejectReasonField massCancelRejectReason = new MassCancelRejectReasonField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sendingTime, clordid, symbol, symbolSfx, sideOptional, lowerThanPrice, higherThanPrice, cancelGroupId, massCancelRejectReason);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The time the message was sent, nanoseconds since the unix epoch
     *
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
    }

    /**
     * Unique identifier of the order as assigned by the client, unique within a single trading day
     *
     * @return the Clordid field
     */
    public ClordidField clordid() {
        return clordid;
    }

    /**
     * Cms symbol tradable instrument
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Cms symbol suffix, additional information about the security such as preferred or warrants
     *
     * @return the SymbolSfx field
     */
    public SymbolSfxField symbolSfx() {
        return symbolSfx;
    }

    /**
     * Side of order; null when side is not used as a cancel filter
     *
     * @return the SideOptional field
     */
    public SideOptionalField sideOptional() {
        return sideOptional;
    }

    /**
     * Mass cancel filter including any order with a lower or equal limit price; usable only with a specific symbol
     *
     * @return the LowerThanPrice field
     */
    public LowerThanPriceField lowerThanPrice() {
        return lowerThanPrice;
    }

    /**
     * Mass cancel filter including any order with a higher or equal limit price; usable only with a specific symbol
     *
     * @return the HigherThanPrice field
     */
    public HigherThanPriceField higherThanPrice() {
        return higherThanPrice;
    }

    /**
     * Unique identifier of a custom cancel group
     *
     * @return the CancelGroupId field
     */
    public CancelGroupIdField cancelGroupId() {
        return cancelGroupId;
    }

    /**
     * Code identifying the reason a mass cancellation request was rejected
     *
     * @return the MassCancelRejectReason field
     */
    public MassCancelRejectReasonField massCancelRejectReason() {
        return massCancelRejectReason;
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
        return Optional.ofNullable(sendingTime.value());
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
        if (!sendingTime.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeField.BYTE_LENGTH;
        if (!clordid.parse(data, cursor)) {
            return false;
        }
        cursor += ClordidField.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!symbolSfx.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolSfxField.BYTE_LENGTH;
        if (!sideOptional.parse(data, cursor)) {
            return false;
        }
        cursor += SideOptionalField.BYTE_LENGTH;
        if (!lowerThanPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowerThanPriceField.BYTE_LENGTH;
        if (!higherThanPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HigherThanPriceField.BYTE_LENGTH;
        if (!cancelGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += CancelGroupIdField.BYTE_LENGTH;
        return massCancelRejectReason.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sendingTime.encode(data, cursor);
        cursor = clordid.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = symbolSfx.encode(data, cursor);
        cursor = sideOptional.encode(data, cursor);
        cursor = lowerThanPrice.encode(data, cursor);
        cursor = higherThanPrice.encode(data, cursor);
        cursor = cancelGroupId.encode(data, cursor);
        cursor = massCancelRejectReason.encode(data, cursor);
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
            case "SendingTime" -> Optional.of(sendingTime);
            case "Clordid" -> Optional.of(clordid);
            case "Symbol" -> Optional.of(symbol);
            case "SymbolSfx" -> Optional.of(symbolSfx);
            case "SideOptional" -> Optional.of(sideOptional);
            case "LowerThanPrice" -> Optional.of(lowerThanPrice);
            case "HigherThanPrice" -> Optional.of(higherThanPrice);
            case "CancelGroupId" -> Optional.of(cancelGroupId);
            case "MassCancelRejectReason" -> Optional.of(massCancelRejectReason);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MassCancelRejectMessage message)) {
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
        if (!(other instanceof MassCancelRejectMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
