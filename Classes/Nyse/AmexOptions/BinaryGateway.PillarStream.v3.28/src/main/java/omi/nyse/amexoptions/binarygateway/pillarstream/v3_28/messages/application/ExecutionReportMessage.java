package omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.stream.IntStream;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.ClOrdIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.ContraClearingAccountField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.ContraClearingFirmField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.ContraCoveredOrUncoveredField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.ContraCrossTypeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.ContraCustomerOrFirmField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.ContraMarketMakerField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.ContraMpidField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.ContraOpenCloseField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.CoveredOrUncoveredField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.CrossIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.CumQtyField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.DealIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.LastPxField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.LastQtyField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.LeavesQtyField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.LiquidityIndicatorField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.LocateReqdUField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.MarketMakerField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.MpidField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.MultilegReportingTypeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.OpenCloseUField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.OrderIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.ParticipantTypeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.ReasonCodeField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.SideUField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.SymbolIdField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.TransactTimeUField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.fields.UserDataField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.structs.OptionalOrderAddOn;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Field;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.PrintOptions;

/**
 * Represents the ExecutionReportMessage message from the BinaryGateway protocol.
 *
 * <p>Execution Report Message</p>
 */
public final class ExecutionReportMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 132;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Report Message";

    /**
     * Exchange application time
     */
    private final TransactTimeUField transactTimeU = new TransactTimeUField();

    /**
     * Identifier of the security; both sides of a cross must match
     */
    private final SymbolIdField symbolId = new SymbolIdField();

    /**
     * Firm identifier; must match original order on cancel/replace
     */
    private final MpidField mpid = new MpidField();

    /**
     * Exchange-assigned identifier of the most recent order
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Client order identifier unique per Username and MPID
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * Exchange-assigned transaction identifier for both sides of a trade
     */
    private final DealIdField dealId = new DealIdField();

    /**
     * Price of the current fill or partial fill
     */
    private final LastPxField lastPx = new LastPxField();

    /**
     * Remaining quantity open on the order
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * Total executed quantity for the order
     */
    private final CumQtyField cumQty = new CumQtyField();

    /**
     * Quantity executed in this execution event
     */
    private final LastQtyField lastQty = new LastQtyField();

    /**
     * Liquidity indicator for the execution
     */
    private final LiquidityIndicatorField liquidityIndicator = new LiquidityIndicatorField();

    /**
     * Indicates single-leg, multi-leg, or individual leg execution
     */
    private final MultilegReportingTypeField multilegReportingType = new MultilegReportingTypeField();

    /**
     * Locate requirement indicator
     */
    private final LocateReqdUField locateReqdU = new LocateReqdUField();

    /**
     * Participant classification
     */
    private final ParticipantTypeField participantType = new ParticipantTypeField();

    /**
     * Matching engine reason code qualifying the event
     */
    private final ReasonCodeField reasonCode = new ReasonCodeField();

    /**
     * Customer-defined free text with restricted ASCII characters
     */
    private final UserDataField userData = new UserDataField();

    /**
     * Optional side change; zero indicates no change
     */
    private final SideUField sideU = new SideUField();

    /**
     * Market maker identifier required for market maker capacity
     */
    private final MarketMakerField marketMaker = new MarketMakerField();

    /**
     * Contra party Market Maker identifier
     */
    private final ContraMarketMakerField contraMarketMaker = new ContraMarketMakerField();

    /**
     * Contra party clearing firm number
     */
    private final ContraClearingFirmField contraClearingFirm = new ContraClearingFirmField();

    /**
     * Contra party MPID
     */
    private final ContraMpidField contraMpid = new ContraMpidField();

    /**
     * Contra side open/close indicator
     */
    private final ContraOpenCloseField contraOpenClose = new ContraOpenCloseField();

    /**
     * Contra side capacity
     */
    private final ContraCustomerOrFirmField contraCustomerOrFirm = new ContraCustomerOrFirmField();

    /**
     * Contra party clearing account
     */
    private final ContraClearingAccountField contraClearingAccount = new ContraClearingAccountField();

    /**
     * Cross type of the contra side
     */
    private final ContraCrossTypeField contraCrossType = new ContraCrossTypeField();

    /**
     * Identifies exposed or covered side for contra
     */
    private final ContraCoveredOrUncoveredField contraCoveredOrUncovered = new ContraCoveredOrUncoveredField();

    /**
     * Identifies exposed or covered side of this order
     */
    private final CoveredOrUncoveredField coveredOrUncovered = new CoveredOrUncoveredField();

    /**
     * Client-assigned identifier for the cross order
     */
    private final CrossIdField crossId = new CrossIdField();

    /**
     * Sender’s open/close position
     */
    private final OpenCloseUField openCloseU = new OpenCloseUField();

    /**
     * OptionalOrderAddOn
     */
    private final OptionalOrderAddOn optionalOrderAddOn = new OptionalOrderAddOn();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(transactTimeU, symbolId, mpid, orderId, clOrdId, dealId, lastPx, leavesQty, cumQty, lastQty, liquidityIndicator, multilegReportingType, locateReqdU, participantType, reasonCode, userData, sideU, marketMaker, contraMarketMaker, contraClearingFirm, contraMpid, contraOpenClose, contraCustomerOrFirm, contraClearingAccount, contraCrossType, contraCoveredOrUncovered, coveredOrUncovered, crossId, openCloseU);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Exchange application time
     *
     * @return the TransactTimeU field
     */
    public TransactTimeUField transactTimeU() {
        return transactTimeU;
    }

    /**
     * Identifier of the security; both sides of a cross must match
     *
     * @return the SymbolId field
     */
    public SymbolIdField symbolId() {
        return symbolId;
    }

    /**
     * Firm identifier; must match original order on cancel/replace
     *
     * @return the Mpid field
     */
    public MpidField mpid() {
        return mpid;
    }

    /**
     * Exchange-assigned identifier of the most recent order
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Client order identifier unique per Username and MPID
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * Exchange-assigned transaction identifier for both sides of a trade
     *
     * @return the DealId field
     */
    public DealIdField dealId() {
        return dealId;
    }

    /**
     * Price of the current fill or partial fill
     *
     * @return the LastPx field
     */
    public LastPxField lastPx() {
        return lastPx;
    }

    /**
     * Remaining quantity open on the order
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
    }

    /**
     * Total executed quantity for the order
     *
     * @return the CumQty field
     */
    public CumQtyField cumQty() {
        return cumQty;
    }

    /**
     * Quantity executed in this execution event
     *
     * @return the LastQty field
     */
    public LastQtyField lastQty() {
        return lastQty;
    }

    /**
     * Liquidity indicator for the execution
     *
     * @return the LiquidityIndicator field
     */
    public LiquidityIndicatorField liquidityIndicator() {
        return liquidityIndicator;
    }

    /**
     * Indicates single-leg, multi-leg, or individual leg execution
     *
     * @return the MultilegReportingType field
     */
    public MultilegReportingTypeField multilegReportingType() {
        return multilegReportingType;
    }

    /**
     * Locate requirement indicator
     *
     * @return the LocateReqdU field
     */
    public LocateReqdUField locateReqdU() {
        return locateReqdU;
    }

    /**
     * Participant classification
     *
     * @return the ParticipantType field
     */
    public ParticipantTypeField participantType() {
        return participantType;
    }

    /**
     * Matching engine reason code qualifying the event
     *
     * @return the ReasonCode field
     */
    public ReasonCodeField reasonCode() {
        return reasonCode;
    }

    /**
     * Customer-defined free text with restricted ASCII characters
     *
     * @return the UserData field
     */
    public UserDataField userData() {
        return userData;
    }

    /**
     * Optional side change; zero indicates no change
     *
     * @return the SideU field
     */
    public SideUField sideU() {
        return sideU;
    }

    /**
     * Market maker identifier required for market maker capacity
     *
     * @return the MarketMaker field
     */
    public MarketMakerField marketMaker() {
        return marketMaker;
    }

    /**
     * Contra party Market Maker identifier
     *
     * @return the ContraMarketMaker field
     */
    public ContraMarketMakerField contraMarketMaker() {
        return contraMarketMaker;
    }

    /**
     * Contra party clearing firm number
     *
     * @return the ContraClearingFirm field
     */
    public ContraClearingFirmField contraClearingFirm() {
        return contraClearingFirm;
    }

    /**
     * Contra party MPID
     *
     * @return the ContraMpid field
     */
    public ContraMpidField contraMpid() {
        return contraMpid;
    }

    /**
     * Contra side open/close indicator
     *
     * @return the ContraOpenClose field
     */
    public ContraOpenCloseField contraOpenClose() {
        return contraOpenClose;
    }

    /**
     * Contra side capacity
     *
     * @return the ContraCustomerOrFirm field
     */
    public ContraCustomerOrFirmField contraCustomerOrFirm() {
        return contraCustomerOrFirm;
    }

    /**
     * Contra party clearing account
     *
     * @return the ContraClearingAccount field
     */
    public ContraClearingAccountField contraClearingAccount() {
        return contraClearingAccount;
    }

    /**
     * Cross type of the contra side
     *
     * @return the ContraCrossType field
     */
    public ContraCrossTypeField contraCrossType() {
        return contraCrossType;
    }

    /**
     * Identifies exposed or covered side for contra
     *
     * @return the ContraCoveredOrUncovered field
     */
    public ContraCoveredOrUncoveredField contraCoveredOrUncovered() {
        return contraCoveredOrUncovered;
    }

    /**
     * Identifies exposed or covered side of this order
     *
     * @return the CoveredOrUncovered field
     */
    public CoveredOrUncoveredField coveredOrUncovered() {
        return coveredOrUncovered;
    }

    /**
     * Client-assigned identifier for the cross order
     *
     * @return the CrossId field
     */
    public CrossIdField crossId() {
        return crossId;
    }

    /**
     * Sender’s open/close position
     *
     * @return the OpenCloseU field
     */
    public OpenCloseUField openCloseU() {
        return openCloseU;
    }

    /**
     * OptionalOrderAddOn
     *
     * @return the OptionalOrderAddOn record
     */
    public OptionalOrderAddOn optionalOrderAddOn() {
        return optionalOrderAddOn;
    }

    /**
     * Returns whether the fields before the OptionalOrderAddOn put it on the wire.
     *
     * <p>Decode reads the OptionalOrderAddOn where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the OptionalOrderAddOn is on the wire
     */
    public boolean optionalOrderAddOnPresent() {
        return seqMsgLengthInputKnown && seqMsgLengthInput == 183L;
    }

    private long seqMsgLengthInput;

    private boolean seqMsgLengthInputGiven;

    private boolean seqMsgLengthInputKnown;

    /**
     * Gives this message the SeqMsgLength that the bytes around it state, which its rules read.
     *
     * <p>Where none is given, a decode takes it from the bytes it is handed, which this message must then fill. A given value is kept until another is given.</p>
     *
     * @param value the SeqMsgLength
     */
    public void seqMsgLengthInput(long value) {
        this.seqMsgLengthInput = value;
        this.seqMsgLengthInputGiven = true;
        this.seqMsgLengthInputKnown = true;
    }

    /**
     * Returns the SeqMsgLength this message's rules read: as given, or as its width stated it at its last decode.
     *
     * @return the SeqMsgLength, or empty when none is given or known
     */
    public OptionalLong seqMsgLengthInput() {
        return seqMsgLengthInputKnown ? OptionalLong.of(seqMsgLengthInput) : OptionalLong.empty();
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + (optionalOrderAddOnPresent() ? optionalOrderAddOn.byteLength() : 0);
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 8;
        cursor += 4;
        cursor += 4;
        cursor += 8;
        cursor += 8;
        cursor += 8;
        cursor += 8;
        cursor += 4;
        cursor += 4;
        cursor += 4;
        cursor += 4;
        cursor += 1;
        runs.add(cursor).add(1);
        cursor += 1;
        runs.add(cursor).add(2);
        cursor += 2;
        cursor += 1;
        cursor += 1;
        cursor += 2;
        cursor += 10;
        cursor += 1;
        cursor += 10;
        cursor += 10;
        cursor += 5;
        cursor += 4;
        cursor += 1;
        cursor += 1;
        cursor += 5;
        cursor += 2;
        cursor += 1;
        cursor += 1;
        cursor += 8;
        cursor += 1;
        if (optionalOrderAddOnPresent()) {
            for (int[] run = OptionalOrderAddOn.padding(), index = { 0 }; index[0] < run.length; index[0] += 2) {
                runs.add(cursor + run[index[0]]).add(run[index[0] + 1]);
            }
            cursor += OptionalOrderAddOn.BYTE_LENGTH;
        }
        return cursor;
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        if (!seqMsgLengthInputGiven) {
            seqMsgLengthInput = (long) (end - offset) + 4L;
            seqMsgLengthInputKnown = true;
        }
        int cursor = offset;
        if (!transactTimeU.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeUField.BYTE_LENGTH;
        if (!symbolId.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIdField.BYTE_LENGTH;
        if (!mpid.parse(data, cursor)) {
            return false;
        }
        cursor += MpidField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!dealId.parse(data, cursor)) {
            return false;
        }
        cursor += DealIdField.BYTE_LENGTH;
        if (!lastPx.parse(data, cursor)) {
            return false;
        }
        cursor += LastPxField.BYTE_LENGTH;
        if (!leavesQty.parse(data, cursor)) {
            return false;
        }
        cursor += LeavesQtyField.BYTE_LENGTH;
        if (!cumQty.parse(data, cursor)) {
            return false;
        }
        cursor += CumQtyField.BYTE_LENGTH;
        if (!lastQty.parse(data, cursor)) {
            return false;
        }
        cursor += LastQtyField.BYTE_LENGTH;
        if (!liquidityIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += LiquidityIndicatorField.BYTE_LENGTH;
        if (!multilegReportingType.parse(data, cursor)) {
            return false;
        }
        cursor += MultilegReportingTypeField.BYTE_LENGTH;
        cursor += 3; // padding
        if (!locateReqdU.parse(data, cursor)) {
            return false;
        }
        cursor += LocateReqdUField.BYTE_LENGTH;
        if (!participantType.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantTypeField.BYTE_LENGTH;
        if (!reasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += ReasonCodeField.BYTE_LENGTH;
        if (!userData.parse(data, cursor)) {
            return false;
        }
        cursor += UserDataField.BYTE_LENGTH;
        if (!sideU.parse(data, cursor)) {
            return false;
        }
        cursor += SideUField.BYTE_LENGTH;
        if (!marketMaker.parse(data, cursor)) {
            return false;
        }
        cursor += MarketMakerField.BYTE_LENGTH;
        if (!contraMarketMaker.parse(data, cursor)) {
            return false;
        }
        cursor += ContraMarketMakerField.BYTE_LENGTH;
        if (!contraClearingFirm.parse(data, cursor)) {
            return false;
        }
        cursor += ContraClearingFirmField.BYTE_LENGTH;
        if (!contraMpid.parse(data, cursor)) {
            return false;
        }
        cursor += ContraMpidField.BYTE_LENGTH;
        if (!contraOpenClose.parse(data, cursor)) {
            return false;
        }
        cursor += ContraOpenCloseField.BYTE_LENGTH;
        if (!contraCustomerOrFirm.parse(data, cursor)) {
            return false;
        }
        cursor += ContraCustomerOrFirmField.BYTE_LENGTH;
        if (!contraClearingAccount.parse(data, cursor)) {
            return false;
        }
        cursor += ContraClearingAccountField.BYTE_LENGTH;
        if (!contraCrossType.parse(data, cursor)) {
            return false;
        }
        cursor += ContraCrossTypeField.BYTE_LENGTH;
        if (!contraCoveredOrUncovered.parse(data, cursor)) {
            return false;
        }
        cursor += ContraCoveredOrUncoveredField.BYTE_LENGTH;
        if (!coveredOrUncovered.parse(data, cursor)) {
            return false;
        }
        cursor += CoveredOrUncoveredField.BYTE_LENGTH;
        if (!crossId.parse(data, cursor)) {
            return false;
        }
        cursor += CrossIdField.BYTE_LENGTH;
        if (!openCloseU.parse(data, cursor)) {
            return false;
        }
        cursor += OpenCloseUField.BYTE_LENGTH;
        if (optionalOrderAddOnPresent()) {
            if (!optionalOrderAddOn.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += optionalOrderAddOn.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }

        return seqMsgLengthInputGiven || cursor == end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = transactTimeU.encode(data, cursor);
        cursor = symbolId.encode(data, cursor);
        cursor = mpid.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = dealId.encode(data, cursor);
        cursor = lastPx.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
        cursor = cumQty.encode(data, cursor);
        cursor = lastQty.encode(data, cursor);
        cursor = liquidityIndicator.encode(data, cursor);
        cursor = multilegReportingType.encode(data, cursor);
        if (buffer != null && buffer.length >= 68) {
            System.arraycopy(buffer, 65, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
        cursor = locateReqdU.encode(data, cursor);
        cursor = participantType.encode(data, cursor);
        cursor = reasonCode.encode(data, cursor);
        cursor = userData.encode(data, cursor);
        cursor = sideU.encode(data, cursor);
        cursor = marketMaker.encode(data, cursor);
        cursor = contraMarketMaker.encode(data, cursor);
        cursor = contraClearingFirm.encode(data, cursor);
        cursor = contraMpid.encode(data, cursor);
        cursor = contraOpenClose.encode(data, cursor);
        cursor = contraCustomerOrFirm.encode(data, cursor);
        cursor = contraClearingAccount.encode(data, cursor);
        cursor = contraCrossType.encode(data, cursor);
        cursor = contraCoveredOrUncovered.encode(data, cursor);
        cursor = coveredOrUncovered.encode(data, cursor);
        cursor = crossId.encode(data, cursor);
        cursor = openCloseU.encode(data, cursor);
        if (optionalOrderAddOnPresent()) {
            cursor = optionalOrderAddOn.encode(data, cursor);
        }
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
        optionalOrderAddOn.clear();
        this.seqMsgLengthInputKnown = seqMsgLengthInputGiven;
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
        return !optionalOrderAddOnPresent() || optionalOrderAddOn.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (optionalOrderAddOnPresent() && !optionalOrderAddOn.isValid()) {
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
            case "TransactTimeU" -> Optional.of(transactTimeU);
            case "SymbolId" -> Optional.of(symbolId);
            case "Mpid" -> Optional.of(mpid);
            case "OrderId" -> Optional.of(orderId);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "DealId" -> Optional.of(dealId);
            case "LastPx" -> Optional.of(lastPx);
            case "LeavesQty" -> Optional.of(leavesQty);
            case "CumQty" -> Optional.of(cumQty);
            case "LastQty" -> Optional.of(lastQty);
            case "LiquidityIndicator" -> Optional.of(liquidityIndicator);
            case "MultilegReportingType" -> Optional.of(multilegReportingType);
            case "LocateReqdU" -> Optional.of(locateReqdU);
            case "ParticipantType" -> Optional.of(participantType);
            case "ReasonCode" -> Optional.of(reasonCode);
            case "UserData" -> Optional.of(userData);
            case "SideU" -> Optional.of(sideU);
            case "MarketMaker" -> Optional.of(marketMaker);
            case "ContraMarketMaker" -> Optional.of(contraMarketMaker);
            case "ContraClearingFirm" -> Optional.of(contraClearingFirm);
            case "ContraMpid" -> Optional.of(contraMpid);
            case "ContraOpenClose" -> Optional.of(contraOpenClose);
            case "ContraCustomerOrFirm" -> Optional.of(contraCustomerOrFirm);
            case "ContraClearingAccount" -> Optional.of(contraClearingAccount);
            case "ContraCrossType" -> Optional.of(contraCrossType);
            case "ContraCoveredOrUncovered" -> Optional.of(contraCoveredOrUncovered);
            case "CoveredOrUncovered" -> Optional.of(coveredOrUncovered);
            case "CrossId" -> Optional.of(crossId);
            case "OpenCloseU" -> Optional.of(openCloseU);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExecutionReportMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(optionalOrderAddOn.diffFields(message.optionalOrderAddOn));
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
            if (optionalOrderAddOnPresent()) {
                builder.append(", ");
                optionalOrderAddOn.toFormattedString(builder, options);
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
        if (optionalOrderAddOnPresent()) {
            optionalOrderAddOn.toFormattedString(builder, nested);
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
        if (!(other instanceof ExecutionReportMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && optionalOrderAddOn.equals(message.optionalOrderAddOn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, optionalOrderAddOn);
    }
}
