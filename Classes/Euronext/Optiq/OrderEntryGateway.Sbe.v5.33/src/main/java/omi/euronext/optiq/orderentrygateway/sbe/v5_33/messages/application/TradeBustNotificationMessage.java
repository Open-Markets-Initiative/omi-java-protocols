package omi.euronext.optiq.orderentrygateway.sbe.v5_33.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.BookInField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.BookOutTimeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.EmmField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.ExecutionIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.FirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.LastSharesField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.LastTradedPxField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.LisTransactionIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.MsgSeqNumField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.OegInFromMeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.OegOutToMemberOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.ParentExecIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.ParentSymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.ParentTradeUniqueIdentifierField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.SymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.fields.TradeUniqueIdentifierField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.types.Message;
import omi.euronext.optiq.orderentrygateway.sbe.v5_33.types.PrintOptions;

/**
 * Represents the TradeBustNotificationMessage message from the OrderEntryGateway protocol.
 *
 * <p>TradeBustNotificationMessage</p>
 */
public final class TradeBustNotificationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 113;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Bust Notification Message";

    /**
     * msgSeqNum
     */
    private final MsgSeqNumField msgSeqNum = new MsgSeqNumField();

    /**
     * firmID
     */
    private final FirmIdField firmId = new FirmIdField();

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
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * eMM
     */
    private final EmmField emm = new EmmField();

    /**
     * executionID
     */
    private final ExecutionIdField executionId = new ExecutionIdField();

    /**
     * lastTradedPx
     */
    private final LastTradedPxField lastTradedPx = new LastTradedPxField();

    /**
     * lastShares
     */
    private final LastSharesField lastShares = new LastSharesField();

    /**
     * lISTransactionID
     */
    private final LisTransactionIdField lisTransactionId = new LisTransactionIdField();

    /**
     * parentExecID
     */
    private final ParentExecIdField parentExecId = new ParentExecIdField();

    /**
     * parentSymbolIndex
     */
    private final ParentSymbolIndexField parentSymbolIndex = new ParentSymbolIndexField();

    /**
     * tradeUniqueIdentifier
     */
    private final TradeUniqueIdentifierField tradeUniqueIdentifier = new TradeUniqueIdentifierField();

    /**
     * parentTradeUniqueIdentifier
     */
    private final ParentTradeUniqueIdentifierField parentTradeUniqueIdentifier = new ParentTradeUniqueIdentifierField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(msgSeqNum, firmId, bookIn, bookOutTimeOptional, oegInFromMeOptional, oegOutToMemberOptional, symbolIndex, emm, executionId, lastTradedPx, lastShares, lisTransactionId, parentExecId, parentSymbolIndex, tradeUniqueIdentifier, parentTradeUniqueIdentifier);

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
     * executionID
     *
     * @return the ExecutionId field
     */
    public ExecutionIdField executionId() {
        return executionId;
    }

    /**
     * lastTradedPx
     *
     * @return the LastTradedPx field
     */
    public LastTradedPxField lastTradedPx() {
        return lastTradedPx;
    }

    /**
     * lastShares
     *
     * @return the LastShares field
     */
    public LastSharesField lastShares() {
        return lastShares;
    }

    /**
     * lISTransactionID
     *
     * @return the LisTransactionId field
     */
    public LisTransactionIdField lisTransactionId() {
        return lisTransactionId;
    }

    /**
     * parentExecID
     *
     * @return the ParentExecId field
     */
    public ParentExecIdField parentExecId() {
        return parentExecId;
    }

    /**
     * parentSymbolIndex
     *
     * @return the ParentSymbolIndex field
     */
    public ParentSymbolIndexField parentSymbolIndex() {
        return parentSymbolIndex;
    }

    /**
     * tradeUniqueIdentifier
     *
     * @return the TradeUniqueIdentifier field
     */
    public TradeUniqueIdentifierField tradeUniqueIdentifier() {
        return tradeUniqueIdentifier;
    }

    /**
     * parentTradeUniqueIdentifier
     *
     * @return the ParentTradeUniqueIdentifier field
     */
    public ParentTradeUniqueIdentifierField parentTradeUniqueIdentifier() {
        return parentTradeUniqueIdentifier;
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
        return Optional.ofNullable(bookIn.value());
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!emm.parse(data, cursor)) {
            return false;
        }
        cursor += EmmField.BYTE_LENGTH;
        if (!executionId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionIdField.BYTE_LENGTH;
        if (!lastTradedPx.parse(data, cursor)) {
            return false;
        }
        cursor += LastTradedPxField.BYTE_LENGTH;
        if (!lastShares.parse(data, cursor)) {
            return false;
        }
        cursor += LastSharesField.BYTE_LENGTH;
        if (!lisTransactionId.parse(data, cursor)) {
            return false;
        }
        cursor += LisTransactionIdField.BYTE_LENGTH;
        if (!parentExecId.parse(data, cursor)) {
            return false;
        }
        cursor += ParentExecIdField.BYTE_LENGTH;
        if (!parentSymbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += ParentSymbolIndexField.BYTE_LENGTH;
        if (!tradeUniqueIdentifier.parse(data, cursor)) {
            return false;
        }
        cursor += TradeUniqueIdentifierField.BYTE_LENGTH;
        return parentTradeUniqueIdentifier.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = msgSeqNum.encode(data, cursor);
        cursor = firmId.encode(data, cursor);
        cursor = bookIn.encode(data, cursor);
        cursor = bookOutTimeOptional.encode(data, cursor);
        cursor = oegInFromMeOptional.encode(data, cursor);
        cursor = oegOutToMemberOptional.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = emm.encode(data, cursor);
        cursor = executionId.encode(data, cursor);
        cursor = lastTradedPx.encode(data, cursor);
        cursor = lastShares.encode(data, cursor);
        cursor = lisTransactionId.encode(data, cursor);
        cursor = parentExecId.encode(data, cursor);
        cursor = parentSymbolIndex.encode(data, cursor);
        cursor = tradeUniqueIdentifier.encode(data, cursor);
        cursor = parentTradeUniqueIdentifier.encode(data, cursor);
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
            case "BookIn" -> Optional.of(bookIn);
            case "BookOutTimeOptional" -> Optional.of(bookOutTimeOptional);
            case "OegInFromMeOptional" -> Optional.of(oegInFromMeOptional);
            case "OegOutToMemberOptional" -> Optional.of(oegOutToMemberOptional);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "Emm" -> Optional.of(emm);
            case "ExecutionId" -> Optional.of(executionId);
            case "LastTradedPx" -> Optional.of(lastTradedPx);
            case "LastShares" -> Optional.of(lastShares);
            case "LisTransactionId" -> Optional.of(lisTransactionId);
            case "ParentExecId" -> Optional.of(parentExecId);
            case "ParentSymbolIndex" -> Optional.of(parentSymbolIndex);
            case "TradeUniqueIdentifier" -> Optional.of(tradeUniqueIdentifier);
            case "ParentTradeUniqueIdentifier" -> Optional.of(parentTradeUniqueIdentifier);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeBustNotificationMessage message)) {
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
        if (!(other instanceof TradeBustNotificationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
