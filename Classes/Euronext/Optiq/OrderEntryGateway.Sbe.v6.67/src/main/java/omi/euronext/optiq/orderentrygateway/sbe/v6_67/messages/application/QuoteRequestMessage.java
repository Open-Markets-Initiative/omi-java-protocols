package omi.euronext.optiq.orderentrygateway.sbe.v6_67.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.AccountNumberField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.AccountTypeOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.ClMsgSeqNumField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.ClearingFirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.ClearingInstructionField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.ClientIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.ClientIdentificationShortcodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.ClientOrderIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.DarkExecutionInstructionField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.EmmField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.EndClientField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.ExecutionWithinFirmShortCodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.FirmIdField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.FirmIdPublicationField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.InvestmentDecisionWFirmShortCodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.MifidIndicatorsOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.MinOrderQtyField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.NonExecutingBrokerShortCodeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.OpenCloseField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.OrderQtyField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.RfqTypeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.SendingTimeField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.SideOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.SymbolIndexField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.TechnicalOriginField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.fields.TradingCapacityOptionalField;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.structs.FreeTextGroups;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.structs.RfqOptionalFieldGroups;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.types.Field;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.types.Message;
import omi.euronext.optiq.orderentrygateway.sbe.v6_67.types.PrintOptions;

/**
 * Represents the QuoteRequestMessage message from the OrderEntryGateway protocol.
 *
 * <p>QuoteRequestMessage</p>
 */
public final class QuoteRequestMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 120;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Quote Request Message";

    /**
     * clMsgSeqNum
     */
    private final ClMsgSeqNumField clMsgSeqNum = new ClMsgSeqNumField();

    /**
     * firmID
     */
    private final FirmIdField firmId = new FirmIdField();

    /**
     * sendingTime
     */
    private final SendingTimeField sendingTime = new SendingTimeField();

    /**
     * executionWithinFirmShortCode
     */
    private final ExecutionWithinFirmShortCodeField executionWithinFirmShortCode = new ExecutionWithinFirmShortCodeField();

    /**
     * clientIdentificationShortcode
     */
    private final ClientIdentificationShortcodeField clientIdentificationShortcode = new ClientIdentificationShortcodeField();

    /**
     * clientOrderID
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * orderQty
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * symbolIndex
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * eMM
     */
    private final EmmField emm = new EmmField();

    /**
     * side
     */
    private final SideOptionalField sideOptional = new SideOptionalField();

    /**
     * firmIDPublication
     */
    private final FirmIdPublicationField firmIdPublication = new FirmIdPublicationField();

    /**
     * endClient
     */
    private final EndClientField endClient = new EndClientField();

    /**
     * DarkExecutionInstruction_set bit set
     */
    private final DarkExecutionInstructionField darkExecutionInstruction = new DarkExecutionInstructionField();

    /**
     * minOrderQty
     */
    private final MinOrderQtyField minOrderQty = new MinOrderQtyField();

    /**
     * accountType
     */
    private final AccountTypeOptionalField accountTypeOptional = new AccountTypeOptionalField();

    /**
     * tradingCapacity
     */
    private final TradingCapacityOptionalField tradingCapacityOptional = new TradingCapacityOptionalField();

    /**
     * MiFIDIndicators_set bit set
     */
    private final MifidIndicatorsOptionalField mifidIndicatorsOptional = new MifidIndicatorsOptionalField();

    /**
     * investmentDecisionWFirmShortCode
     */
    private final InvestmentDecisionWFirmShortCodeField investmentDecisionWFirmShortCode = new InvestmentDecisionWFirmShortCodeField();

    /**
     * nonExecutingBrokerShortCode
     */
    private final NonExecutingBrokerShortCodeField nonExecutingBrokerShortCode = new NonExecutingBrokerShortCodeField();

    /**
     * clearingFirmID
     */
    private final ClearingFirmIdField clearingFirmId = new ClearingFirmIdField();

    /**
     * clientID
     */
    private final ClientIdField clientId = new ClientIdField();

    /**
     * accountNumber
     */
    private final AccountNumberField accountNumber = new AccountNumberField();

    /**
     * technicalOrigin
     */
    private final TechnicalOriginField technicalOrigin = new TechnicalOriginField();

    /**
     * OpenClose_set bit set
     */
    private final OpenCloseField openClose = new OpenCloseField();

    /**
     * clearingInstruction
     */
    private final ClearingInstructionField clearingInstruction = new ClearingInstructionField();

    /**
     * rFQType
     */
    private final RfqTypeField rfqType = new RfqTypeField();

    /**
     * FreeTextSection Block
     */
    private final FreeTextGroups freeTextGroups = new FreeTextGroups();

    /**
     * RFQOptionalFields Block
     */
    private final RfqOptionalFieldGroups rfqOptionalFieldGroups = new RfqOptionalFieldGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clMsgSeqNum, firmId, sendingTime, executionWithinFirmShortCode, clientIdentificationShortcode, clientOrderId, orderQty, symbolIndex, emm, sideOptional, firmIdPublication, endClient, darkExecutionInstruction, minOrderQty, accountTypeOptional, tradingCapacityOptional, mifidIndicatorsOptional, investmentDecisionWFirmShortCode, nonExecutingBrokerShortCode, clearingFirmId, clientId, accountNumber, technicalOrigin, openClose, clearingInstruction, rfqType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * clMsgSeqNum
     *
     * @return the ClMsgSeqNum field
     */
    public ClMsgSeqNumField clMsgSeqNum() {
        return clMsgSeqNum;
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
     * executionWithinFirmShortCode
     *
     * @return the ExecutionWithinFirmShortCode field
     */
    public ExecutionWithinFirmShortCodeField executionWithinFirmShortCode() {
        return executionWithinFirmShortCode;
    }

    /**
     * clientIdentificationShortcode
     *
     * @return the ClientIdentificationShortcode field
     */
    public ClientIdentificationShortcodeField clientIdentificationShortcode() {
        return clientIdentificationShortcode;
    }

    /**
     * clientOrderID
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
    }

    /**
     * orderQty
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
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
     * side
     *
     * @return the SideOptional field
     */
    public SideOptionalField sideOptional() {
        return sideOptional;
    }

    /**
     * firmIDPublication
     *
     * @return the FirmIdPublication field
     */
    public FirmIdPublicationField firmIdPublication() {
        return firmIdPublication;
    }

    /**
     * endClient
     *
     * @return the EndClient field
     */
    public EndClientField endClient() {
        return endClient;
    }

    /**
     * DarkExecutionInstruction_set bit set
     *
     * @return the DarkExecutionInstruction field
     */
    public DarkExecutionInstructionField darkExecutionInstruction() {
        return darkExecutionInstruction;
    }

    /**
     * minOrderQty
     *
     * @return the MinOrderQty field
     */
    public MinOrderQtyField minOrderQty() {
        return minOrderQty;
    }

    /**
     * accountType
     *
     * @return the AccountTypeOptional field
     */
    public AccountTypeOptionalField accountTypeOptional() {
        return accountTypeOptional;
    }

    /**
     * tradingCapacity
     *
     * @return the TradingCapacityOptional field
     */
    public TradingCapacityOptionalField tradingCapacityOptional() {
        return tradingCapacityOptional;
    }

    /**
     * MiFIDIndicators_set bit set
     *
     * @return the MifidIndicatorsOptional field
     */
    public MifidIndicatorsOptionalField mifidIndicatorsOptional() {
        return mifidIndicatorsOptional;
    }

    /**
     * investmentDecisionWFirmShortCode
     *
     * @return the InvestmentDecisionWFirmShortCode field
     */
    public InvestmentDecisionWFirmShortCodeField investmentDecisionWFirmShortCode() {
        return investmentDecisionWFirmShortCode;
    }

    /**
     * nonExecutingBrokerShortCode
     *
     * @return the NonExecutingBrokerShortCode field
     */
    public NonExecutingBrokerShortCodeField nonExecutingBrokerShortCode() {
        return nonExecutingBrokerShortCode;
    }

    /**
     * clearingFirmID
     *
     * @return the ClearingFirmId field
     */
    public ClearingFirmIdField clearingFirmId() {
        return clearingFirmId;
    }

    /**
     * clientID
     *
     * @return the ClientId field
     */
    public ClientIdField clientId() {
        return clientId;
    }

    /**
     * accountNumber
     *
     * @return the AccountNumber field
     */
    public AccountNumberField accountNumber() {
        return accountNumber;
    }

    /**
     * technicalOrigin
     *
     * @return the TechnicalOrigin field
     */
    public TechnicalOriginField technicalOrigin() {
        return technicalOrigin;
    }

    /**
     * OpenClose_set bit set
     *
     * @return the OpenClose field
     */
    public OpenCloseField openClose() {
        return openClose;
    }

    /**
     * clearingInstruction
     *
     * @return the ClearingInstruction field
     */
    public ClearingInstructionField clearingInstruction() {
        return clearingInstruction;
    }

    /**
     * rFQType
     *
     * @return the RfqType field
     */
    public RfqTypeField rfqType() {
        return rfqType;
    }

    /**
     * FreeTextSection Block
     *
     * @return the FreeTextGroups record
     */
    public FreeTextGroups freeTextGroups() {
        return freeTextGroups;
    }

    /**
     * RFQOptionalFields Block
     *
     * @return the RfqOptionalFieldGroups record
     */
    public RfqOptionalFieldGroups rfqOptionalFieldGroups() {
        return rfqOptionalFieldGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + freeTextGroups.byteLength() - FreeTextGroups.MINIMUM_BYTE_LENGTH + rfqOptionalFieldGroups.byteLength() - RfqOptionalFieldGroups.MINIMUM_BYTE_LENGTH;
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!clMsgSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += ClMsgSeqNumField.BYTE_LENGTH;
        if (!firmId.parse(data, cursor)) {
            return false;
        }
        cursor += FirmIdField.BYTE_LENGTH;
        if (!sendingTime.parse(data, cursor)) {
            return false;
        }
        cursor += SendingTimeField.BYTE_LENGTH;
        if (!executionWithinFirmShortCode.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionWithinFirmShortCodeField.BYTE_LENGTH;
        if (!clientIdentificationShortcode.parse(data, cursor)) {
            return false;
        }
        cursor += ClientIdentificationShortcodeField.BYTE_LENGTH;
        if (!clientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientOrderIdField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!emm.parse(data, cursor)) {
            return false;
        }
        cursor += EmmField.BYTE_LENGTH;
        if (!sideOptional.parse(data, cursor)) {
            return false;
        }
        cursor += SideOptionalField.BYTE_LENGTH;
        if (!firmIdPublication.parse(data, cursor)) {
            return false;
        }
        cursor += FirmIdPublicationField.BYTE_LENGTH;
        if (!endClient.parse(data, cursor)) {
            return false;
        }
        cursor += EndClientField.BYTE_LENGTH;
        if (!darkExecutionInstruction.parse(data, cursor)) {
            return false;
        }
        cursor += DarkExecutionInstructionField.BYTE_LENGTH;
        if (!minOrderQty.parse(data, cursor)) {
            return false;
        }
        cursor += MinOrderQtyField.BYTE_LENGTH;
        if (!accountTypeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += AccountTypeOptionalField.BYTE_LENGTH;
        if (!tradingCapacityOptional.parse(data, cursor)) {
            return false;
        }
        cursor += TradingCapacityOptionalField.BYTE_LENGTH;
        if (!mifidIndicatorsOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MifidIndicatorsOptionalField.BYTE_LENGTH;
        if (!investmentDecisionWFirmShortCode.parse(data, cursor)) {
            return false;
        }
        cursor += InvestmentDecisionWFirmShortCodeField.BYTE_LENGTH;
        if (!nonExecutingBrokerShortCode.parse(data, cursor)) {
            return false;
        }
        cursor += NonExecutingBrokerShortCodeField.BYTE_LENGTH;
        if (!clearingFirmId.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingFirmIdField.BYTE_LENGTH;
        if (!clientId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientIdField.BYTE_LENGTH;
        if (!accountNumber.parse(data, cursor)) {
            return false;
        }
        cursor += AccountNumberField.BYTE_LENGTH;
        if (!technicalOrigin.parse(data, cursor)) {
            return false;
        }
        cursor += TechnicalOriginField.BYTE_LENGTH;
        if (!openClose.parse(data, cursor)) {
            return false;
        }
        cursor += OpenCloseField.BYTE_LENGTH;
        if (!clearingInstruction.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingInstructionField.BYTE_LENGTH;
        if (!rfqType.parse(data, cursor)) {
            return false;
        }
        cursor += RfqTypeField.BYTE_LENGTH;
        if (!freeTextGroups.parseFrom(data, cursor, end - 2)) {
            return false;
        }
        cursor += freeTextGroups.byteLength();
        if (end - cursor < 2) {
            return false;
        }
        if (!rfqOptionalFieldGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += rfqOptionalFieldGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = clMsgSeqNum.encode(data, cursor);
        cursor = firmId.encode(data, cursor);
        cursor = sendingTime.encode(data, cursor);
        cursor = executionWithinFirmShortCode.encode(data, cursor);
        cursor = clientIdentificationShortcode.encode(data, cursor);
        cursor = clientOrderId.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = symbolIndex.encode(data, cursor);
        cursor = emm.encode(data, cursor);
        cursor = sideOptional.encode(data, cursor);
        cursor = firmIdPublication.encode(data, cursor);
        cursor = endClient.encode(data, cursor);
        cursor = darkExecutionInstruction.encode(data, cursor);
        cursor = minOrderQty.encode(data, cursor);
        cursor = accountTypeOptional.encode(data, cursor);
        cursor = tradingCapacityOptional.encode(data, cursor);
        cursor = mifidIndicatorsOptional.encode(data, cursor);
        cursor = investmentDecisionWFirmShortCode.encode(data, cursor);
        cursor = nonExecutingBrokerShortCode.encode(data, cursor);
        cursor = clearingFirmId.encode(data, cursor);
        cursor = clientId.encode(data, cursor);
        cursor = accountNumber.encode(data, cursor);
        cursor = technicalOrigin.encode(data, cursor);
        cursor = openClose.encode(data, cursor);
        cursor = clearingInstruction.encode(data, cursor);
        cursor = rfqType.encode(data, cursor);
        cursor = freeTextGroups.encode(data, cursor);
        cursor = rfqOptionalFieldGroups.encode(data, cursor);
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
        freeTextGroups.clear();
        rfqOptionalFieldGroups.clear();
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
        if (!freeTextGroups.isRecognized()) {
            return false;
        }
        return rfqOptionalFieldGroups.isRecognized();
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
        if (!freeTextGroups.isValid()) {
            return false;
        }
        if (!rfqOptionalFieldGroups.isValid()) {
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
        if (!clMsgSeqNum.isDecoded()) {
            return Optional.of(clMsgSeqNum);
        }
        if (!firmId.isDecoded()) {
            return Optional.of(firmId);
        }
        if (!sendingTime.isDecoded()) {
            return Optional.of(sendingTime);
        }
        if (!executionWithinFirmShortCode.isDecoded()) {
            return Optional.of(executionWithinFirmShortCode);
        }
        if (!clientIdentificationShortcode.isDecoded()) {
            return Optional.of(clientIdentificationShortcode);
        }
        if (!clientOrderId.isDecoded()) {
            return Optional.of(clientOrderId);
        }
        if (!orderQty.isDecoded()) {
            return Optional.of(orderQty);
        }
        if (!symbolIndex.isDecoded()) {
            return Optional.of(symbolIndex);
        }
        if (!emm.isDecoded()) {
            return Optional.of(emm);
        }
        if (!sideOptional.isDecoded()) {
            return Optional.of(sideOptional);
        }
        if (!firmIdPublication.isDecoded()) {
            return Optional.of(firmIdPublication);
        }
        if (!endClient.isDecoded()) {
            return Optional.of(endClient);
        }
        if (!darkExecutionInstruction.isDecoded()) {
            return Optional.of(darkExecutionInstruction);
        }
        if (!minOrderQty.isDecoded()) {
            return Optional.of(minOrderQty);
        }
        if (!accountTypeOptional.isDecoded()) {
            return Optional.of(accountTypeOptional);
        }
        if (!tradingCapacityOptional.isDecoded()) {
            return Optional.of(tradingCapacityOptional);
        }
        if (!mifidIndicatorsOptional.isDecoded()) {
            return Optional.of(mifidIndicatorsOptional);
        }
        if (!investmentDecisionWFirmShortCode.isDecoded()) {
            return Optional.of(investmentDecisionWFirmShortCode);
        }
        if (!nonExecutingBrokerShortCode.isDecoded()) {
            return Optional.of(nonExecutingBrokerShortCode);
        }
        if (!clearingFirmId.isDecoded()) {
            return Optional.of(clearingFirmId);
        }
        if (!clientId.isDecoded()) {
            return Optional.of(clientId);
        }
        if (!accountNumber.isDecoded()) {
            return Optional.of(accountNumber);
        }
        if (!technicalOrigin.isDecoded()) {
            return Optional.of(technicalOrigin);
        }
        if (!openClose.isDecoded()) {
            return Optional.of(openClose);
        }
        if (!clearingInstruction.isDecoded()) {
            return Optional.of(clearingInstruction);
        }
        if (!rfqType.isDecoded()) {
            return Optional.of(rfqType);
        }
        if (!freeTextGroups.isDecoded()) {
            return freeTextGroups.failedAt();
        }
        if (!rfqOptionalFieldGroups.isDecoded()) {
            return rfqOptionalFieldGroups.failedAt();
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
            case "ClMsgSeqNum" -> Optional.of(clMsgSeqNum);
            case "FirmId" -> Optional.of(firmId);
            case "SendingTime" -> Optional.of(sendingTime);
            case "ExecutionWithinFirmShortCode" -> Optional.of(executionWithinFirmShortCode);
            case "ClientIdentificationShortcode" -> Optional.of(clientIdentificationShortcode);
            case "ClientOrderId" -> Optional.of(clientOrderId);
            case "OrderQty" -> Optional.of(orderQty);
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "Emm" -> Optional.of(emm);
            case "SideOptional" -> Optional.of(sideOptional);
            case "FirmIdPublication" -> Optional.of(firmIdPublication);
            case "EndClient" -> Optional.of(endClient);
            case "DarkExecutionInstruction" -> Optional.of(darkExecutionInstruction);
            case "MinOrderQty" -> Optional.of(minOrderQty);
            case "AccountTypeOptional" -> Optional.of(accountTypeOptional);
            case "TradingCapacityOptional" -> Optional.of(tradingCapacityOptional);
            case "MifidIndicatorsOptional" -> Optional.of(mifidIndicatorsOptional);
            case "InvestmentDecisionWFirmShortCode" -> Optional.of(investmentDecisionWFirmShortCode);
            case "NonExecutingBrokerShortCode" -> Optional.of(nonExecutingBrokerShortCode);
            case "ClearingFirmId" -> Optional.of(clearingFirmId);
            case "ClientId" -> Optional.of(clientId);
            case "AccountNumber" -> Optional.of(accountNumber);
            case "TechnicalOrigin" -> Optional.of(technicalOrigin);
            case "OpenClose" -> Optional.of(openClose);
            case "ClearingInstruction" -> Optional.of(clearingInstruction);
            case "RfqType" -> Optional.of(rfqType);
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
        changed.addAll(freeTextGroups.diffFields(message.freeTextGroups));
        changed.addAll(rfqOptionalFieldGroups.diffFields(message.rfqOptionalFieldGroups));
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
            freeTextGroups.toFormattedString(builder, options);
            builder.append(", ");
            rfqOptionalFieldGroups.toFormattedString(builder, options);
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
        freeTextGroups.toFormattedString(builder, nested);
        rfqOptionalFieldGroups.toFormattedString(builder, nested);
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
        return fields.equals(message.fields) && freeTextGroups.equals(message.freeTextGroups) && rfqOptionalFieldGroups.equals(message.rfqOptionalFieldGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, freeTextGroups, rfqOptionalFieldGroups);
    }
}
