package omi.euronext.optiq.orderentrygateway.sbe.v6_71.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.AckQualifiersOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.BookInField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.BookOutTimeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.ClientOrderIdOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.EmmField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.FirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.KillReasonField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.MsgSeqNumField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.OegInFromMeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.OegInFromMemberField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.OegOutTimeToMeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.OegOutToMemberOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.OrderIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.OrderQualifiersExtensionField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.OrigClientOrderIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.SendingTimeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.fields.SymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.structs.MifidFieldsGroups;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.types.Message;
import omi.euronext.optiq.orderentrygateway.sbe.v6_71.types.PrintOptions;

/**
 * Represents the KillMessage message from the OrderEntryGateway protocol.
 *
 * <p>KillMessage</p>
 */
public final class KillMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 104;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Kill Message";

    /**
     * msgSeqNum
     */
    private final MsgSeqNumField msgSeqNum = new MsgSeqNumField();

    /**
     * firmID
     */
    private final FirmIdField firmId = new FirmIdField();

    /**
     * sendingTime
     */
    private final SendingTimeOptionalField sendingTimeOptional = new SendingTimeOptionalField();

    /**
     * oEGINFromMember
     */
    private final OegInFromMemberField oegInFromMember = new OegInFromMemberField();

    /**
     * oEGOUTTimeToME
     */
    private final OegOutTimeToMeField oegOutTimeToMe = new OegOutTimeToMeField();

    /**
     * bookIn
     */
    private final BookInField bookIn = new BookInField();

    /**
     * bookOUTTime
     */
    private final BookOutTimeOptionalField bookOutTimeOptional = new BookOutTimeOptionalField();

    /**
     * oEGINFromME
     */
    private final OegInFromMeOptionalField oegInFromMeOptional = new OegInFromMeOptionalField();

    /**
     * oEGOUTToMember
     */
    private final OegOutToMemberOptionalField oegOutToMemberOptional = new OegOutToMemberOptionalField();

    /**
     * clientOrderID
     */
    private final ClientOrderIdOptionalField clientOrderIdOptional = new ClientOrderIdOptionalField();

    /**
     * origClientOrderID
     */
    private final OrigClientOrderIdField origClientOrderId = new OrigClientOrderIdField();

    /**
     * orderID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * eMM
     */
    private final EmmField emm = new EmmField();

    /**
     * killReason
     */
    private final KillReasonField killReason = new KillReasonField();

    /**
     * AckQualifiers_set bit set
     */
    private final AckQualifiersOptionalField ackQualifiersOptional = new AckQualifiersOptionalField();

    /**
     * OrderQualifiersExtension_set bit set
     */
    private final OrderQualifiersExtensionField orderQualifiersExtension = new OrderQualifiersExtensionField();

    /**
     * MiFIDFields Block
     */
    private final MifidFieldsGroups mifidFieldsGroups = new MifidFieldsGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(msgSeqNum, firmId, sendingTimeOptional, oegInFromMember, oegOutTimeToMe, bookIn, bookOutTimeOptional, oegInFromMeOptional, oegOutToMemberOptional, clientOrderIdOptional, origClientOrderId, orderId, symbolIndex, emm, killReason, ackQualifiersOptional, orderQualifiersExtension);

    private byte[] buffer;

    private boolean decoded;

    /**
     * msgSeqNum
     *
     * @return the MsgSeqNum field
     */
    public MsgSeqNumField msgSeqNum() {
        return msgSeqNum;
    }

    /**
     * firmID
     *
     * @return the FirmId field
     */
    public FirmIdField firmId() {
        return firmId;
    }

    /**
     * sendingTime
     *
     * @return the SendingTimeOptional field
     */
    public SendingTimeOptionalField sendingTimeOptional() {
        return sendingTimeOptional;
    }

    /**
     * oEGINFromMember
     *
     * @return the OegInFromMember field
     */
    public OegInFromMemberField oegInFromMember() {
        return oegInFromMember;
    }

    /**
     * oEGOUTTimeToME
     *
     * @return the OegOutTimeToMe field
     */
    public OegOutTimeToMeField oegOutTimeToMe() {
        return oegOutTimeToMe;
    }

    /**
     * bookIn
     *
     * @return the BookIn field
     */
    public BookInField bookIn() {
        return bookIn;
    }

    /**
     * bookOUTTime
     *
     * @return the BookOutTimeOptional field
     */
    public BookOutTimeOptionalField bookOutTimeOptional() {
        return bookOutTimeOptional;
    }

    /**
     * oEGINFromME
     *
     * @return the OegInFromMeOptional field
     */
    public OegInFromMeOptionalField oegInFromMeOptional() {
        return oegInFromMeOptional;
    }

    /**
     * oEGOUTToMember
     *
     * @return the OegOutToMemberOptional field
     */
    public OegOutToMemberOptionalField oegOutToMemberOptional() {
        return oegOutToMemberOptional;
    }

    /**
     * clientOrderID
     *
     * @return the ClientOrderIdOptional field
     */
    public ClientOrderIdOptionalField clientOrderIdOptional() {
        return clientOrderIdOptional;
    }

    /**
     * origClientOrderID
     *
     * @return the OrigClientOrderId field
     */
    public OrigClientOrderIdField origClientOrderId() {
        return origClientOrderId;
    }

    /**
     * orderID
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * symbolIndex
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * eMM
     *
     * @return the Emm field
     */
    public EmmField emm() {
        return emm;
    }

    /**
     * killReason
     *
     * @return the KillReason field
     */
    public KillReasonField killReason() {
        return killReason;
    }

    /**
     * AckQualifiers_set bit set
     *
     * @return the AckQualifiersOptional field
     */
    public AckQualifiersOptionalField ackQualifiersOptional() {
        return ackQualifiersOptional;
    }

    /**
     * OrderQualifiersExtension_set bit set
     *
     * @return the OrderQualifiersExtension field
     */
    public OrderQualifiersExtensionField orderQualifiersExtension() {
        return orderQualifiersExtension;
    }

    /**
     * MiFIDFields Block
     *
     * @return the MifidFieldsGroups record
     */
    public MifidFieldsGroups mifidFieldsGroups() {
        return mifidFieldsGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + mifidFieldsGroups.byteLength() - MifidFieldsGroups.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(sendingTimeOptional.value());
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!msgSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += MsgSeqNumField.BYTE_LENGTH;
        if (!firmId.parse(data, cursor)) {
            return false;
        }
        cursor += FirmIdField.BYTE_LENGTH;
        if (!sendingTimeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeOptionalField.BYTE_LENGTH;
        if (!oegInFromMember.parse(data, cursor)) {
            return false;
        }
        cursor += OegInFromMemberField.BYTE_LENGTH;
        if (!oegOutTimeToMe.parse(data, cursor)) {
            return false;
        }
        cursor += OegOutTimeToMeField.BYTE_LENGTH;
        if (!bookIn.parse(data, cursor)) {
            return false;
        }
        cursor += BookInField.BYTE_LENGTH;
        if (!bookOutTimeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += BookOutTimeOptionalField.BYTE_LENGTH;
        if (!oegInFromMeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += OegInFromMeOptionalField.BYTE_LENGTH;
        if (!oegOutToMemberOptional.parse(data, cursor)) {
            return false;
        }
        cursor += OegOutToMemberOptionalField.BYTE_LENGTH;
        if (!clientOrderIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += ClientOrderIdOptionalField.BYTE_LENGTH;
        if (!origClientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrigClientOrderIdField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!emm.parse(data, cursor)) {
            return false;
        }
        cursor += EmmField.BYTE_LENGTH;
        if (!killReason.parse(data, cursor)) {
            return false;
        }
        cursor += KillReasonField.BYTE_LENGTH;
        if (!ackQualifiersOptional.parse(data, cursor)) {
            return false;
        }
        cursor += AckQualifiersOptionalField.BYTE_LENGTH;
        if (!orderQualifiersExtension.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQualifiersExtensionField.BYTE_LENGTH;
        if (!mifidFieldsGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += mifidFieldsGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = msgSeqNum.encode(data, cursor);
        cursor = firmId.encode(data, cursor);
        cursor = sendingTimeOptional.encode(data, cursor);
        cursor = oegInFromMember.encode(data, cursor);
        cursor = oegOutTimeToMe.encode(data, cursor);
        cursor = bookIn.encode(data, cursor);
        cursor = bookOutTimeOptional.encode(data, cursor);
        cursor = oegInFromMeOptional.encode(data, cursor);
        cursor = oegOutToMemberOptional.encode(data, cursor);
        cursor = clientOrderIdOptional.encode(data, cursor);
        cursor = origClientOrderId.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = emm.encode(data, cursor);
        cursor = killReason.encode(data, cursor);
        cursor = ackQualifiersOptional.encode(data, cursor);
        cursor = orderQualifiersExtension.encode(data, cursor);
        cursor = mifidFieldsGroups.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        mifidFieldsGroups.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return mifidFieldsGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!mifidFieldsGroups.isValid()) {
            return false;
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
        if (!msgSeqNum.isDecoded()) {
            return Optional.of(msgSeqNum);
        }
        if (!firmId.isDecoded()) {
            return Optional.of(firmId);
        }
        if (!sendingTimeOptional.isDecoded()) {
            return Optional.of(sendingTimeOptional);
        }
        if (!oegInFromMember.isDecoded()) {
            return Optional.of(oegInFromMember);
        }
        if (!oegOutTimeToMe.isDecoded()) {
            return Optional.of(oegOutTimeToMe);
        }
        if (!bookIn.isDecoded()) {
            return Optional.of(bookIn);
        }
        if (!bookOutTimeOptional.isDecoded()) {
            return Optional.of(bookOutTimeOptional);
        }
        if (!oegInFromMeOptional.isDecoded()) {
            return Optional.of(oegInFromMeOptional);
        }
        if (!oegOutToMemberOptional.isDecoded()) {
            return Optional.of(oegOutToMemberOptional);
        }
        if (!clientOrderIdOptional.isDecoded()) {
            return Optional.of(clientOrderIdOptional);
        }
        if (!origClientOrderId.isDecoded()) {
            return Optional.of(origClientOrderId);
        }
        if (!orderId.isDecoded()) {
            return Optional.of(orderId);
        }
        if (!symbolIndex.isDecoded()) {
            return Optional.of(symbolIndex);
        }
        if (!emm.isDecoded()) {
            return Optional.of(emm);
        }
        if (!killReason.isDecoded()) {
            return Optional.of(killReason);
        }
        if (!ackQualifiersOptional.isDecoded()) {
            return Optional.of(ackQualifiersOptional);
        }
        if (!orderQualifiersExtension.isDecoded()) {
            return Optional.of(orderQualifiersExtension);
        }
        if (!mifidFieldsGroups.isDecoded()) {
            return mifidFieldsGroups.failedAt();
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
            case "MsgSeqNum" -> Optional.of(msgSeqNum);
            case "FirmId" -> Optional.of(firmId);
            case "SendingTimeOptional" -> Optional.of(sendingTimeOptional);
            case "OegInFromMember" -> Optional.of(oegInFromMember);
            case "OegOutTimeToMe" -> Optional.of(oegOutTimeToMe);
            case "BookIn" -> Optional.of(bookIn);
            case "BookOutTimeOptional" -> Optional.of(bookOutTimeOptional);
            case "OegInFromMeOptional" -> Optional.of(oegInFromMeOptional);
            case "OegOutToMemberOptional" -> Optional.of(oegOutToMemberOptional);
            case "ClientOrderIdOptional" -> Optional.of(clientOrderIdOptional);
            case "OrigClientOrderId" -> Optional.of(origClientOrderId);
            case "OrderId" -> Optional.of(orderId);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "Emm" -> Optional.of(emm);
            case "KillReason" -> Optional.of(killReason);
            case "AckQualifiersOptional" -> Optional.of(ackQualifiersOptional);
            case "OrderQualifiersExtension" -> Optional.of(orderQualifiersExtension);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof KillMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(mifidFieldsGroups.diffFields(message.mifidFieldsGroups));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            mifidFieldsGroups.toFormattedString(builder, options);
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
        mifidFieldsGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof KillMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && mifidFieldsGroups.equals(message.mifidFieldsGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, mifidFieldsGroups);
    }
}
