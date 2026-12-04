package omi.euronext.optiq.orderentrygateway.sbe.v5_51.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.BookInOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.BookOutTimeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.EmmOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.ErrorCodeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.ExchangeIoiIdOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.FirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.IoiIdOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.IoiQualityIndicationField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.IoiQuantityField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.IoiSideField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.IoiTypeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.MsgSeqNumField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.OegInFromMeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.OegInFromMemberField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.OegOutTimeToMeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.OegOutToMemberOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.OrderQuantityField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.OriginalIoiidField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.SendingTimeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.fields.SymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.types.Message;
import omi.euronext.optiq.orderentrygateway.sbe.v5_51.types.PrintOptions;

/**
 * Represents the WaveForLiquidityNotificationMessage message from the OrderEntryGateway protocol.
 *
 * <p>WaveForLiquidityNotificationMessage</p>
 */
public final class WaveForLiquidityNotificationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 111;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Wave For Liquidity Notification Message";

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
    private final SendingTimeField sendingTime = new SendingTimeField();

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
    private final BookInOptionalField bookInOptional = new BookInOptionalField();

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
     * iOIID
     */
    private final IoiIdOptionalField ioiIdOptional = new IoiIdOptionalField();

    /**
     * exchangeIOIID
     */
    private final ExchangeIoiIdOptionalField exchangeIoiIdOptional = new ExchangeIoiIdOptionalField();

    /**
     * iOIType
     */
    private final IoiTypeField ioiType = new IoiTypeField();

    /**
     * originalIOIID
     */
    private final OriginalIoiidField originalIoiid = new OriginalIoiidField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * eMM
     */
    private final EmmOptionalField emmOptional = new EmmOptionalField();

    /**
     * iOISide
     */
    private final IoiSideField ioiSide = new IoiSideField();

    /**
     * orderQuantity
     */
    private final OrderQuantityField orderQuantity = new OrderQuantityField();

    /**
     * iOIQuantity
     */
    private final IoiQuantityField ioiQuantity = new IoiQuantityField();

    /**
     * iOIQualityIndication
     */
    private final IoiQualityIndicationField ioiQualityIndication = new IoiQualityIndicationField();

    /**
     * errorCode
     */
    private final ErrorCodeOptionalField errorCodeOptional = new ErrorCodeOptionalField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(msgSeqNum, firmId, sendingTime, oegInFromMember, oegOutTimeToMe, bookInOptional, bookOutTimeOptional, oegInFromMeOptional, oegOutToMemberOptional, ioiIdOptional, exchangeIoiIdOptional, ioiType, originalIoiid, symbolIndex, emmOptional, ioiSide, orderQuantity, ioiQuantity, ioiQualityIndication, errorCodeOptional);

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
     * @return the SendingTime field
     */
    public SendingTimeField sendingTime() {
        return sendingTime;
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
     * @return the BookInOptional field
     */
    public BookInOptionalField bookInOptional() {
        return bookInOptional;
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
     * iOIID
     *
     * @return the IoiIdOptional field
     */
    public IoiIdOptionalField ioiIdOptional() {
        return ioiIdOptional;
    }

    /**
     * exchangeIOIID
     *
     * @return the ExchangeIoiIdOptional field
     */
    public ExchangeIoiIdOptionalField exchangeIoiIdOptional() {
        return exchangeIoiIdOptional;
    }

    /**
     * iOIType
     *
     * @return the IoiType field
     */
    public IoiTypeField ioiType() {
        return ioiType;
    }

    /**
     * originalIOIID
     *
     * @return the OriginalIoiid field
     */
    public OriginalIoiidField originalIoiid() {
        return originalIoiid;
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
     * @return the EmmOptional field
     */
    public EmmOptionalField emmOptional() {
        return emmOptional;
    }

    /**
     * iOISide
     *
     * @return the IoiSide field
     */
    public IoiSideField ioiSide() {
        return ioiSide;
    }

    /**
     * orderQuantity
     *
     * @return the OrderQuantity field
     */
    public OrderQuantityField orderQuantity() {
        return orderQuantity;
    }

    /**
     * iOIQuantity
     *
     * @return the IoiQuantity field
     */
    public IoiQuantityField ioiQuantity() {
        return ioiQuantity;
    }

    /**
     * iOIQualityIndication
     *
     * @return the IoiQualityIndication field
     */
    public IoiQualityIndicationField ioiQualityIndication() {
        return ioiQualityIndication;
    }

    /**
     * errorCode
     *
     * @return the ErrorCodeOptional field
     */
    public ErrorCodeOptionalField errorCodeOptional() {
        return errorCodeOptional;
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
        if (!msgSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += MsgSeqNumField.BYTE_LENGTH;
        if (!firmId.parse(data, cursor)) {
            return false;
        }
        cursor += FirmIdField.BYTE_LENGTH;
        if (!sendingTime.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeField.BYTE_LENGTH;
        if (!oegInFromMember.parse(data, cursor)) {
            return false;
        }
        cursor += OegInFromMemberField.BYTE_LENGTH;
        if (!oegOutTimeToMe.parse(data, cursor)) {
            return false;
        }
        cursor += OegOutTimeToMeField.BYTE_LENGTH;
        if (!bookInOptional.parse(data, cursor)) {
            return false;
        }
        cursor += BookInOptionalField.BYTE_LENGTH;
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
        if (!ioiIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += IoiIdOptionalField.BYTE_LENGTH;
        if (!exchangeIoiIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeIoiIdOptionalField.BYTE_LENGTH;
        if (!ioiType.parse(data, cursor)) {
            return false;
        }
        cursor += IoiTypeField.BYTE_LENGTH;
        if (!originalIoiid.parse(data, cursor)) {
            return false;
        }
        cursor += OriginalIoiidField.BYTE_LENGTH;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!emmOptional.parse(data, cursor)) {
            return false;
        }
        cursor += EmmOptionalField.BYTE_LENGTH;
        if (!ioiSide.parse(data, cursor)) {
            return false;
        }
        cursor += IoiSideField.BYTE_LENGTH;
        if (!orderQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQuantityField.BYTE_LENGTH;
        if (!ioiQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += IoiQuantityField.BYTE_LENGTH;
        if (!ioiQualityIndication.parse(data, cursor)) {
            return false;
        }
        cursor += IoiQualityIndicationField.BYTE_LENGTH;
        return errorCodeOptional.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = msgSeqNum.encode(data, cursor);
        cursor = firmId.encode(data, cursor);
        cursor = sendingTime.encode(data, cursor);
        cursor = oegInFromMember.encode(data, cursor);
        cursor = oegOutTimeToMe.encode(data, cursor);
        cursor = bookInOptional.encode(data, cursor);
        cursor = bookOutTimeOptional.encode(data, cursor);
        cursor = oegInFromMeOptional.encode(data, cursor);
        cursor = oegOutToMemberOptional.encode(data, cursor);
        cursor = ioiIdOptional.encode(data, cursor);
        cursor = exchangeIoiIdOptional.encode(data, cursor);
        cursor = ioiType.encode(data, cursor);
        cursor = originalIoiid.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = emmOptional.encode(data, cursor);
        cursor = ioiSide.encode(data, cursor);
        cursor = orderQuantity.encode(data, cursor);
        cursor = ioiQuantity.encode(data, cursor);
        cursor = ioiQualityIndication.encode(data, cursor);
        cursor = errorCodeOptional.encode(data, cursor);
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
            case "MsgSeqNum" -> Optional.of(msgSeqNum);
            case "FirmId" -> Optional.of(firmId);
            case "SendingTime" -> Optional.of(sendingTime);
            case "OegInFromMember" -> Optional.of(oegInFromMember);
            case "OegOutTimeToMe" -> Optional.of(oegOutTimeToMe);
            case "BookInOptional" -> Optional.of(bookInOptional);
            case "BookOutTimeOptional" -> Optional.of(bookOutTimeOptional);
            case "OegInFromMeOptional" -> Optional.of(oegInFromMeOptional);
            case "OegOutToMemberOptional" -> Optional.of(oegOutToMemberOptional);
            case "IoiIdOptional" -> Optional.of(ioiIdOptional);
            case "ExchangeIoiIdOptional" -> Optional.of(exchangeIoiIdOptional);
            case "IoiType" -> Optional.of(ioiType);
            case "OriginalIoiid" -> Optional.of(originalIoiid);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "EmmOptional" -> Optional.of(emmOptional);
            case "IoiSide" -> Optional.of(ioiSide);
            case "OrderQuantity" -> Optional.of(orderQuantity);
            case "IoiQuantity" -> Optional.of(ioiQuantity);
            case "IoiQualityIndication" -> Optional.of(ioiQualityIndication);
            case "ErrorCodeOptional" -> Optional.of(errorCodeOptional);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof WaveForLiquidityNotificationMessage message)) {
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
        if (!(other instanceof WaveForLiquidityNotificationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
