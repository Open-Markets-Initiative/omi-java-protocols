package omi.miax.sapphireoptions.expressorders.meo.v1_3_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.fields.ClientMessageIdField;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.fields.ClientSendTimeField;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.fields.MassCancelScopeField;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.fields.MpidField;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.fields.SlapCodesField;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.fields.UnderlyingSymbolField;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.types.Field;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.types.Message;
import omi.miax.sapphireoptions.expressorders.meo.v1_3_a.types.PrintOptions;

/**
 * Represents the LiquidityMassCancelRequest message from the ExpressOrders protocol.
 *
 * <p>Firms can use this message format to request the cancelation of all Simple orders for an MPID for all series for an underlying</p>
 */
public final class LiquidityMassCancelRequest implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Liquidity Mass Cancel Request";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 29, 6 };

    /**
     * Unique message ID assigned by the firm
     */
    private final ClientMessageIdField clientMessageId = new ClientMessageIdField();

    /**
     * Sapphire assigned ID of the Member
     */
    private final MpidField mpid = new MpidField();

    /**
     * Firm's send time for the Liquidities. Nanoseconds since Epoch
     */
    private final ClientSendTimeField clientSendTime = new ClientSendTimeField();

    /**
     * Stock Symbol for the option
     */
    private final UnderlyingSymbolField underlyingSymbol = new UnderlyingSymbolField();

    /**
     * Mass cancel scope
     */
    private final MassCancelScopeField massCancelScope = new MassCancelScopeField();

    /**
     * SLAP codes, one bit per code; bit 0 is the least significant bit
     */
    private final SlapCodesField slapCodes = new SlapCodesField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clientMessageId, mpid, clientSendTime, underlyingSymbol, massCancelScope, slapCodes);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique message ID assigned by the firm
     *
     * @return the ClientMessageId field
     */
    public ClientMessageIdField clientMessageId() {
        return clientMessageId;
    }

    /**
     * Sapphire assigned ID of the Member
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Firm's send time for the Liquidities. Nanoseconds since Epoch
     *
     * @return the ClientSendTime field
     */
    public ClientSendTimeField clientSendTime() {
        return clientSendTime;
    }

    /**
     * Stock Symbol for the option
     *
     * @return the UnderlyingSymbol field
     */
    public UnderlyingSymbolField underlyingSymbol() {
        return underlyingSymbol;
    }

    /**
     * Mass cancel scope
     *
     * @return the MassCancelScope field
     */
    public MassCancelScopeField massCancelScope() {
        return massCancelScope;
    }

    /**
     * SLAP codes, one bit per code; bit 0 is the least significant bit
     *
     * @return the SlapCodes field
     */
    public SlapCodesField slapCodes() {
        return slapCodes;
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
        return PADDING.clone();
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(clientSendTime.value());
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
        if (!clientMessageId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientMessageIdField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!clientSendTime.parse(data, cursor)) {
            return false;
        }
        cursor += ClientSendTimeField.BYTE_LENGTH;
        if (!underlyingSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSymbolField.BYTE_LENGTH;
        if (!massCancelScope.parse(data, cursor)) {
            return false;
        }
        cursor += MassCancelScopeField.BYTE_LENGTH;
        if (!slapCodes.parse(data, cursor)) {
            return false;
        }
        cursor += SlapCodesField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clientMessageId.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = clientSendTime.encode(data, cursor);
        cursor = underlyingSymbol.encode(data, cursor);
        cursor = massCancelScope.encode(data, cursor);
        cursor = slapCodes.encode(data, cursor);
        if (buffer != null && buffer.length >= 35) {
            System.arraycopy(buffer, 29, data, cursor, 6); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 6, (byte) 0); // padding
        }
        cursor += 6;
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
            case "ClientMessageId" -> Optional.of(clientMessageId);
            case "Mpid" -> Optional.of(mpid);
            case "ClientSendTime" -> Optional.of(clientSendTime);
            case "UnderlyingSymbol" -> Optional.of(underlyingSymbol);
            case "MassCancelScope" -> Optional.of(massCancelScope);
            case "SlapCodes" -> Optional.of(slapCodes);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LiquidityMassCancelRequest message)) {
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
        if (!(other instanceof LiquidityMassCancelRequest message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
