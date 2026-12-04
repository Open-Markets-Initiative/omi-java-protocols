package omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AccountBolsaField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AccountField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.AccountMemberField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.CancellationTypeField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.IssuerField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.OrderOrQuoteCancelField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.RequestIdField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SecurityCodeField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SideField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.PrintOptions;

/**
 * Represents the MassOrderquoteCancellationMessage message from the MarketAndOrder protocol.
 *
 * <p>Message sent by the client to request the cancellation of multiple orders and or quotes, based on the specified selection criteria</p>
 */
public final class MassOrderquoteCancellationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Mass Orderquote Cancellation Message";

    /**
     * Request ID (for application feedback)
     */
    private final RequestIdField requestId = new RequestIdField();

    /**
     * Account
     */
    private final AccountField account = new AccountField();

    /**
     * Instrument (or Book) code
     */
    private final SecurityCodeField securityCode = new SecurityCodeField();

    /**
     * Side
     */
    private final SideField side = new SideField();

    /**
     * Cancellation mode
     */
    private final CancellationTypeField cancellationType = new CancellationTypeField();

    /**
     * Issuer
     */
    private final IssuerField issuer = new IssuerField();

    /**
     * Client code
     */
    private final AccountBolsaField accountBolsa = new AccountBolsaField();

    /**
     * Account Member
     */
    private final AccountMemberField accountMember = new AccountMemberField();

    /**
     * Cancellation of orders and/or quotes indicator
     */
    private final OrderOrQuoteCancelField orderOrQuoteCancel = new OrderOrQuoteCancelField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(requestId, account, securityCode, side, cancellationType, issuer, accountBolsa, accountMember, orderOrQuoteCancel);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Request ID (for application feedback)
     *
     * @return the RequestId field
     */
    public RequestIdField requestId() {
        return requestId;
    }

    /**
     * Account
     *
     * @return the Account field
     */
    public AccountField account() {
        return account;
    }

    /**
     * Instrument (or Book) code
     *
     * @return the SecurityCode field
     */
    public SecurityCodeField securityCode() {
        return securityCode;
    }

    /**
     * Side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Cancellation mode
     *
     * @return the CancellationType field
     */
    public CancellationTypeField cancellationType() {
        return cancellationType;
    }

    /**
     * Issuer
     *
     * @return the Issuer field
     */
    public IssuerField issuer() {
        return issuer;
    }

    /**
     * Client code
     *
     * @return the AccountBolsa field
     */
    public AccountBolsaField accountBolsa() {
        return accountBolsa;
    }

    /**
     * Account Member
     *
     * @return the AccountMember field
     */
    public AccountMemberField accountMember() {
        return accountMember;
    }

    /**
     * Cancellation of orders and/or quotes indicator
     *
     * @return the OrderOrQuoteCancel field
     */
    public OrderOrQuoteCancelField orderOrQuoteCancel() {
        return orderOrQuoteCancel;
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
        if (!requestId.parse(data, cursor)) {
            return false;
        }
        cursor += RequestIdField.BYTE_LENGTH;
        if (!account.parse(data, cursor)) {
            return false;
        }
        cursor += AccountField.BYTE_LENGTH;
        if (!securityCode.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityCodeField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!cancellationType.parse(data, cursor)) {
            return false;
        }
        cursor += CancellationTypeField.BYTE_LENGTH;
        if (!issuer.parse(data, cursor)) {
            return false;
        }
        cursor += IssuerField.BYTE_LENGTH;
        if (!accountBolsa.parse(data, cursor)) {
            return false;
        }
        cursor += AccountBolsaField.BYTE_LENGTH;
        if (!accountMember.parse(data, cursor)) {
            return false;
        }
        cursor += AccountMemberField.BYTE_LENGTH;
        return orderOrQuoteCancel.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = requestId.encode(data, cursor);
        cursor = account.encode(data, cursor);
        cursor = securityCode.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = cancellationType.encode(data, cursor);
        cursor = issuer.encode(data, cursor);
        cursor = accountBolsa.encode(data, cursor);
        cursor = accountMember.encode(data, cursor);
        cursor = orderOrQuoteCancel.encode(data, cursor);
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
            case "RequestId" -> Optional.of(requestId);
            case "Account" -> Optional.of(account);
            case "SecurityCode" -> Optional.of(securityCode);
            case "Side" -> Optional.of(side);
            case "CancellationType" -> Optional.of(cancellationType);
            case "Issuer" -> Optional.of(issuer);
            case "AccountBolsa" -> Optional.of(accountBolsa);
            case "AccountMember" -> Optional.of(accountMember);
            case "OrderOrQuoteCancel" -> Optional.of(orderOrQuoteCancel);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MassOrderquoteCancellationMessage message)) {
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
        if (!(other instanceof MassOrderquoteCancellationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
