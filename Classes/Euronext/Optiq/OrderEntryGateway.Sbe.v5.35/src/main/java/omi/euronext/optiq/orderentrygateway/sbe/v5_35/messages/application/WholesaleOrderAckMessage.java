package omi.euronext.optiq.orderentrygateway.sbe.v5_35.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.AckQualifiersField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.BookInOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.BookOutTimeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.ClientOrderIdOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.ContractSymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.ErrorCodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.EscbMembershipField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.ExecutionWithinFirmShortCodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.FirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.LisTransactionIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.MifidIndicatorsField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.MsgSeqNumField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.OegInFromMeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.OegInFromMemberField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.OegOutTimeToMeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.OegOutToMemberOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.PriceOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.QuantityOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.ResponseTypeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.SendingTimeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.StrategyCodeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.WholesaleSideField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.fields.WholesaleTradeTypeField;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.structs.WholesaleAckClearingGroups;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.structs.WholesaleAckLegsGroups;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.types.Message;
import omi.euronext.optiq.orderentrygateway.sbe.v5_35.types.PrintOptions;

/**
 * Represents the WholesaleOrderAckMessage message from the OrderEntryGateway protocol.
 *
 * <p>WholesaleOrderAckMessage</p>
 */
public final class WholesaleOrderAckMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 117;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Wholesale Order Ack Message";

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
     * clientOrderID
     */
    private final ClientOrderIdOptionalField clientOrderIdOptional = new ClientOrderIdOptionalField();

    /**
     * contractSymbolIndex
     */
    private final ContractSymbolIndexField contractSymbolIndex = new ContractSymbolIndexField();

    /**
     * wholesaleTradeType
     */
    private final WholesaleTradeTypeField wholesaleTradeType = new WholesaleTradeTypeField();

    /**
     * lISTransactionID
     */
    private final LisTransactionIdField lisTransactionId = new LisTransactionIdField();

    /**
     * strategyCode
     */
    private final StrategyCodeOptionalField strategyCodeOptional = new StrategyCodeOptionalField();

    /**
     * price
     */
    private final PriceOptionalField priceOptional = new PriceOptionalField();

    /**
     * quantity
     */
    private final QuantityOptionalField quantityOptional = new QuantityOptionalField();

    /**
     * executionWithinFirmShortCode
     */
    private final ExecutionWithinFirmShortCodeField executionWithinFirmShortCode = new ExecutionWithinFirmShortCodeField();

    /**
     * MiFIDIndicators_set bit set
     */
    private final MifidIndicatorsField mifidIndicators = new MifidIndicatorsField();

    /**
     * wholesaleSide
     */
    private final WholesaleSideField wholesaleSide = new WholesaleSideField();

    /**
     * eSCBMembership
     */
    private final EscbMembershipField escbMembership = new EscbMembershipField();

    /**
     * responseType
     */
    private final ResponseTypeField responseType = new ResponseTypeField();

    /**
     * errorCode
     */
    private final ErrorCodeField errorCode = new ErrorCodeField();

    /**
     * AckQualifiers_set bit set
     */
    private final AckQualifiersField ackQualifiers = new AckQualifiersField();

    /**
     * WholesaleAckLegsRep Block
     */
    private final WholesaleAckLegsGroups wholesaleAckLegsGroups = new WholesaleAckLegsGroups();

    /**
     * WholesaleAckClearingRep Block
     */
    private final WholesaleAckClearingGroups wholesaleAckClearingGroups = new WholesaleAckClearingGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(msgSeqNum, firmId, sendingTimeOptional, oegInFromMember, oegOutTimeToMe, bookInOptional, bookOutTimeOptional, oegInFromMeOptional, oegOutToMemberOptional, clientOrderIdOptional, contractSymbolIndex, wholesaleTradeType, lisTransactionId, strategyCodeOptional, priceOptional, quantityOptional, executionWithinFirmShortCode, mifidIndicators, wholesaleSide, escbMembership, responseType, errorCode, ackQualifiers);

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
     * clientOrderID
     *
     * @return the ClientOrderIdOptional field
     */
    public ClientOrderIdOptionalField clientOrderIdOptional() {
        return clientOrderIdOptional;
    }

    /**
     * contractSymbolIndex
     *
     * @return the ContractSymbolIndex field
     */
    public ContractSymbolIndexField contractSymbolIndex() {
        return contractSymbolIndex;
    }

    /**
     * wholesaleTradeType
     *
     * @return the WholesaleTradeType field
     */
    public WholesaleTradeTypeField wholesaleTradeType() {
        return wholesaleTradeType;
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
     * strategyCode
     *
     * @return the StrategyCodeOptional field
     */
    public StrategyCodeOptionalField strategyCodeOptional() {
        return strategyCodeOptional;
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
     * quantity
     *
     * @return the QuantityOptional field
     */
    public QuantityOptionalField quantityOptional() {
        return quantityOptional;
    }

    /**
     * executionWithinFirmShortCode
     *
     * @return the ExecutionWithinFirmShortCode field
     */
    public ExecutionWithinFirmShortCodeField executionWithinFirmShortCode() {
        return executionWithinFirmShortCode;
    }

    /**
     * MiFIDIndicators_set bit set
     *
     * @return the MifidIndicators field
     */
    public MifidIndicatorsField mifidIndicators() {
        return mifidIndicators;
    }

    /**
     * wholesaleSide
     *
     * @return the WholesaleSide field
     */
    public WholesaleSideField wholesaleSide() {
        return wholesaleSide;
    }

    /**
     * eSCBMembership
     *
     * @return the EscbMembership field
     */
    public EscbMembershipField escbMembership() {
        return escbMembership;
    }

    /**
     * responseType
     *
     * @return the ResponseType field
     */
    public ResponseTypeField responseType() {
        return responseType;
    }

    /**
     * errorCode
     *
     * @return the ErrorCode field
     */
    public ErrorCodeField errorCode() {
        return errorCode;
    }

    /**
     * AckQualifiers_set bit set
     *
     * @return the AckQualifiers field
     */
    public AckQualifiersField ackQualifiers() {
        return ackQualifiers;
    }

    /**
     * WholesaleAckLegsRep Block
     *
     * @return the WholesaleAckLegsGroups record
     */
    public WholesaleAckLegsGroups wholesaleAckLegsGroups() {
        return wholesaleAckLegsGroups;
    }

    /**
     * WholesaleAckClearingRep Block
     *
     * @return the WholesaleAckClearingGroups record
     */
    public WholesaleAckClearingGroups wholesaleAckClearingGroups() {
        return wholesaleAckClearingGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + wholesaleAckLegsGroups.byteLength() - WholesaleAckLegsGroups.MINIMUM_BYTE_LENGTH + wholesaleAckClearingGroups.byteLength() - WholesaleAckClearingGroups.MINIMUM_BYTE_LENGTH;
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
        if (!clientOrderIdOptional.parse(data, cursor)) {
            return false;
        }
        cursor += ClientOrderIdOptionalField.BYTE_LENGTH;
        if (!contractSymbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += ContractSymbolIndexField.BYTE_LENGTH;
        if (!wholesaleTradeType.parse(data, cursor)) {
            return false;
        }
        cursor += WholesaleTradeTypeField.BYTE_LENGTH;
        if (!lisTransactionId.parse(data, cursor)) {
            return false;
        }
        cursor += LisTransactionIdField.BYTE_LENGTH;
        if (!strategyCodeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyCodeOptionalField.BYTE_LENGTH;
        if (!priceOptional.parse(data, cursor)) {
            return false;
        }
        cursor += PriceOptionalField.BYTE_LENGTH;
        if (!quantityOptional.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityOptionalField.BYTE_LENGTH;
        if (!executionWithinFirmShortCode.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionWithinFirmShortCodeField.BYTE_LENGTH;
        if (!mifidIndicators.parse(data, cursor)) {
            return false;
        }
        cursor += MifidIndicatorsField.BYTE_LENGTH;
        if (!wholesaleSide.parse(data, cursor)) {
            return false;
        }
        cursor += WholesaleSideField.BYTE_LENGTH;
        if (!escbMembership.parse(data, cursor)) {
            return false;
        }
        cursor += EscbMembershipField.BYTE_LENGTH;
        if (!responseType.parse(data, cursor)) {
            return false;
        }
        cursor += ResponseTypeField.BYTE_LENGTH;
        if (!errorCode.parse(data, cursor)) {
            return false;
        }
        cursor += ErrorCodeField.BYTE_LENGTH;
        if (!ackQualifiers.parse(data, cursor)) {
            return false;
        }
        cursor += AckQualifiersField.BYTE_LENGTH;
        if (!wholesaleAckLegsGroups.parseFrom(data, cursor, end - 2)) {
            return false;
        }
        cursor += wholesaleAckLegsGroups.byteLength();
        if (end - cursor < 2) {
            return false;
        }
        if (!wholesaleAckClearingGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += wholesaleAckClearingGroups.byteLength();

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
        cursor = bookInOptional.encode(data, cursor);
        cursor = bookOutTimeOptional.encode(data, cursor);
        cursor = oegInFromMeOptional.encode(data, cursor);
        cursor = oegOutToMemberOptional.encode(data, cursor);
        cursor = clientOrderIdOptional.encode(data, cursor);
        cursor = contractSymbolIndex.encode(data, cursor);
        cursor = wholesaleTradeType.encode(data, cursor);
        cursor = lisTransactionId.encode(data, cursor);
        cursor = strategyCodeOptional.encode(data, cursor);
        cursor = priceOptional.encode(data, cursor);
        cursor = quantityOptional.encode(data, cursor);
        cursor = executionWithinFirmShortCode.encode(data, cursor);
        cursor = mifidIndicators.encode(data, cursor);
        cursor = wholesaleSide.encode(data, cursor);
        cursor = escbMembership.encode(data, cursor);
        cursor = responseType.encode(data, cursor);
        cursor = errorCode.encode(data, cursor);
        cursor = ackQualifiers.encode(data, cursor);
        cursor = wholesaleAckLegsGroups.encode(data, cursor);
        cursor = wholesaleAckClearingGroups.encode(data, cursor);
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
        wholesaleAckLegsGroups.clear();
        wholesaleAckClearingGroups.clear();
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
        if (!wholesaleAckLegsGroups.isRecognized()) {
            return false;
        }
        return wholesaleAckClearingGroups.isRecognized();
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
        if (!wholesaleAckLegsGroups.isValid()) {
            return false;
        }
        if (!wholesaleAckClearingGroups.isValid()) {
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
        if (!bookInOptional.isDecoded()) {
            return Optional.of(bookInOptional);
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
        if (!contractSymbolIndex.isDecoded()) {
            return Optional.of(contractSymbolIndex);
        }
        if (!wholesaleTradeType.isDecoded()) {
            return Optional.of(wholesaleTradeType);
        }
        if (!lisTransactionId.isDecoded()) {
            return Optional.of(lisTransactionId);
        }
        if (!strategyCodeOptional.isDecoded()) {
            return Optional.of(strategyCodeOptional);
        }
        if (!priceOptional.isDecoded()) {
            return Optional.of(priceOptional);
        }
        if (!quantityOptional.isDecoded()) {
            return Optional.of(quantityOptional);
        }
        if (!executionWithinFirmShortCode.isDecoded()) {
            return Optional.of(executionWithinFirmShortCode);
        }
        if (!mifidIndicators.isDecoded()) {
            return Optional.of(mifidIndicators);
        }
        if (!wholesaleSide.isDecoded()) {
            return Optional.of(wholesaleSide);
        }
        if (!escbMembership.isDecoded()) {
            return Optional.of(escbMembership);
        }
        if (!responseType.isDecoded()) {
            return Optional.of(responseType);
        }
        if (!errorCode.isDecoded()) {
            return Optional.of(errorCode);
        }
        if (!ackQualifiers.isDecoded()) {
            return Optional.of(ackQualifiers);
        }
        if (!wholesaleAckLegsGroups.isDecoded()) {
            return wholesaleAckLegsGroups.failedAt();
        }
        if (!wholesaleAckClearingGroups.isDecoded()) {
            return wholesaleAckClearingGroups.failedAt();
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
            case "BookInOptional" -> Optional.of(bookInOptional);
            case "BookOutTimeOptional" -> Optional.of(bookOutTimeOptional);
            case "OegInFromMeOptional" -> Optional.of(oegInFromMeOptional);
            case "OegOutToMemberOptional" -> Optional.of(oegOutToMemberOptional);
            case "ClientOrderIdOptional" -> Optional.of(clientOrderIdOptional);
            case "ContractSymbolIndex" -> Optional.of(contractSymbolIndex);
            case "WholesaleTradeType" -> Optional.of(wholesaleTradeType);
            case "LisTransactionId" -> Optional.of(lisTransactionId);
            case "StrategyCodeOptional" -> Optional.of(strategyCodeOptional);
            case "PriceOptional" -> Optional.of(priceOptional);
            case "QuantityOptional" -> Optional.of(quantityOptional);
            case "ExecutionWithinFirmShortCode" -> Optional.of(executionWithinFirmShortCode);
            case "MifidIndicators" -> Optional.of(mifidIndicators);
            case "WholesaleSide" -> Optional.of(wholesaleSide);
            case "EscbMembership" -> Optional.of(escbMembership);
            case "ResponseType" -> Optional.of(responseType);
            case "ErrorCode" -> Optional.of(errorCode);
            case "AckQualifiers" -> Optional.of(ackQualifiers);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof WholesaleOrderAckMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(wholesaleAckLegsGroups.diffFields(message.wholesaleAckLegsGroups));
        changed.addAll(wholesaleAckClearingGroups.diffFields(message.wholesaleAckClearingGroups));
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
            wholesaleAckLegsGroups.toFormattedString(builder, options);
            builder.append(", ");
            wholesaleAckClearingGroups.toFormattedString(builder, options);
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
        wholesaleAckLegsGroups.toFormattedString(builder, nested);
        wholesaleAckClearingGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof WholesaleOrderAckMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && wholesaleAckLegsGroups.equals(message.wholesaleAckLegsGroups) && wholesaleAckClearingGroups.equals(message.wholesaleAckClearingGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, wholesaleAckLegsGroups, wholesaleAckClearingGroups);
    }
}
