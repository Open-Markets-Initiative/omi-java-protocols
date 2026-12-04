package omi.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.ApplIdField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.ApplSeqNoField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.BookDepthPriceThresholdField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.Currency1Field;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.Currency2Field;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.DepthOfBookField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.ExDestinationField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.FixingDateField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.LastRptRequestedField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.LotSizeField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.MarketSegmentIdField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.MaxIcebergOrderTipSizeField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.MdPrimaryPortField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.MdSecondaryPortField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.MdSubBookTypeOptionalField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.MinIcebergOrderTipSizeField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.MinQtyField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.MinimumQuoteLifeField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.SecurityRejectReasonField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.SecurityResponseTypeField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.SecurityStatusField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.SecurityTypeField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.SettlDateField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.SettlTypeField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.SymbolField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.TimedOrderMaxDurationField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.fields.TimedOrderMinDurationField;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.structs.SecurityDefinitionMessageIcebergTipDelayGrpGroups;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.structs.SecurityDefinitionMessageLegsGrpGroups;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.structs.SecurityDefinitionMessageRatePrecisionGrpGroups;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.structs.SecurityDefinitionMessageSecAltIDGrpGroups;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.Field;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;
import omi.lseg.ndfmatching.marketdata.sbe.v1_6.types.PrintOptions;

/**
 * Represents the SecurityDefinitionMessage message from the MarketData protocol.
 *
 * <p>SecurityDefinitionMessage</p>
 */
public final class SecurityDefinitionMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 144;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Security Definition Message";

    /**
     * ApplID
     */
    private final ApplIdField applId = new ApplIdField();

    /**
     * ApplSeqNo
     */
    private final ApplSeqNoField applSeqNo = new ApplSeqNoField();

    /**
     * LastRptRequested
     */
    private final LastRptRequestedField lastRptRequested = new LastRptRequestedField();

    /**
     * SecurityStatus
     */
    private final SecurityStatusField securityStatus = new SecurityStatusField();

    /**
     * SecurityType
     */
    private final SecurityTypeField securityType = new SecurityTypeField();

    /**
     * SettlType
     */
    private final SettlTypeField settlType = new SettlTypeField();

    /**
     * SettlDate
     */
    private final SettlDateField settlDate = new SettlDateField();

    /**
     * FixingDate
     */
    private final FixingDateField fixingDate = new FixingDateField();

    /**
     * Currency1
     */
    private final Currency1Field currency1 = new Currency1Field();

    /**
     * Currency2
     */
    private final Currency2Field currency2 = new Currency2Field();

    /**
     * Symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * BookDepthPriceThreshold
     */
    private final BookDepthPriceThresholdField bookDepthPriceThreshold = new BookDepthPriceThresholdField();

    /**
     * DepthOfBook
     */
    private final DepthOfBookField depthOfBook = new DepthOfBookField();

    /**
     * MDPrimaryPort
     */
    private final MdPrimaryPortField mdPrimaryPort = new MdPrimaryPortField();

    /**
     * MDSecondaryPort
     */
    private final MdSecondaryPortField mdSecondaryPort = new MdSecondaryPortField();

    /**
     * MinQty
     */
    private final MinQtyField minQty = new MinQtyField();

    /**
     * LotSize
     */
    private final LotSizeField lotSize = new LotSizeField();

    /**
     * ExDestination
     */
    private final ExDestinationField exDestination = new ExDestinationField();

    /**
     * MarketSegmentID
     */
    private final MarketSegmentIdField marketSegmentId = new MarketSegmentIdField();

    /**
     * MDSubBookType
     */
    private final MdSubBookTypeOptionalField mdSubBookTypeOptional = new MdSubBookTypeOptionalField();

    /**
     * SecurityResponseType
     */
    private final SecurityResponseTypeField securityResponseType = new SecurityResponseTypeField();

    /**
     * SecurityRejectReason
     */
    private final SecurityRejectReasonField securityRejectReason = new SecurityRejectReasonField();

    /**
     * TimedOrderMinDuration
     */
    private final TimedOrderMinDurationField timedOrderMinDuration = new TimedOrderMinDurationField();

    /**
     * TimedOrderMaxDuration
     */
    private final TimedOrderMaxDurationField timedOrderMaxDuration = new TimedOrderMaxDurationField();

    /**
     * MinimumQuoteLife
     */
    private final MinimumQuoteLifeField minimumQuoteLife = new MinimumQuoteLifeField();

    /**
     * MinIcebergOrderTipSize
     */
    private final MinIcebergOrderTipSizeField minIcebergOrderTipSize = new MinIcebergOrderTipSizeField();

    /**
     * MaxIcebergOrderTipSize
     */
    private final MaxIcebergOrderTipSizeField maxIcebergOrderTipSize = new MaxIcebergOrderTipSizeField();

    /**
     * RatePrecisionGrp Block
     */
    private final SecurityDefinitionMessageRatePrecisionGrpGroups securityDefinitionMessageRatePrecisionGrpGroups = new SecurityDefinitionMessageRatePrecisionGrpGroups();

    /**
     * SecAltIDGrp Block
     */
    private final SecurityDefinitionMessageSecAltIDGrpGroups securityDefinitionMessageSecAltIDGrpGroups = new SecurityDefinitionMessageSecAltIDGrpGroups();

    /**
     * LegsGrp Block
     */
    private final SecurityDefinitionMessageLegsGrpGroups securityDefinitionMessageLegsGrpGroups = new SecurityDefinitionMessageLegsGrpGroups();

    /**
     * IcebergTipDelayGrp Block
     */
    private final SecurityDefinitionMessageIcebergTipDelayGrpGroups securityDefinitionMessageIcebergTipDelayGrpGroups = new SecurityDefinitionMessageIcebergTipDelayGrpGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(applId, applSeqNo, lastRptRequested, securityStatus, securityType, settlType, settlDate, fixingDate, currency1, currency2, symbol, bookDepthPriceThreshold, depthOfBook, mdPrimaryPort, mdSecondaryPort, minQty, lotSize, exDestination, marketSegmentId, mdSubBookTypeOptional, securityResponseType, securityRejectReason, timedOrderMinDuration, timedOrderMaxDuration, minimumQuoteLife, minIcebergOrderTipSize, maxIcebergOrderTipSize);

    private byte[] buffer;

    private boolean decoded;

    /**
     * ApplID
     *
     * @return the ApplId field
     */
    public ApplIdField applId() {
        return applId;
    }

    /**
     * ApplSeqNo
     *
     * @return the ApplSeqNo field
     */
    public ApplSeqNoField applSeqNo() {
        return applSeqNo;
    }

    /**
     * LastRptRequested
     *
     * @return the LastRptRequested field
     */
    public LastRptRequestedField lastRptRequested() {
        return lastRptRequested;
    }

    /**
     * SecurityStatus
     *
     * @return the SecurityStatus field
     */
    public SecurityStatusField securityStatus() {
        return securityStatus;
    }

    /**
     * SecurityType
     *
     * @return the SecurityType field
     */
    public SecurityTypeField securityType() {
        return securityType;
    }

    /**
     * SettlType
     *
     * @return the SettlType field
     */
    public SettlTypeField settlType() {
        return settlType;
    }

    /**
     * SettlDate
     *
     * @return the SettlDate field
     */
    public SettlDateField settlDate() {
        return settlDate;
    }

    /**
     * FixingDate
     *
     * @return the FixingDate field
     */
    public FixingDateField fixingDate() {
        return fixingDate;
    }

    /**
     * Currency1
     *
     * @return the Currency1 field
     */
    public Currency1Field currency1() {
        return currency1;
    }

    /**
     * Currency2
     *
     * @return the Currency2 field
     */
    public Currency2Field currency2() {
        return currency2;
    }

    /**
     * Symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * BookDepthPriceThreshold
     *
     * @return the BookDepthPriceThreshold field
     */
    public BookDepthPriceThresholdField bookDepthPriceThreshold() {
        return bookDepthPriceThreshold;
    }

    /**
     * DepthOfBook
     *
     * @return the DepthOfBook field
     */
    public DepthOfBookField depthOfBook() {
        return depthOfBook;
    }

    /**
     * MDPrimaryPort
     *
     * @return the MdPrimaryPort field
     */
    public MdPrimaryPortField mdPrimaryPort() {
        return mdPrimaryPort;
    }

    /**
     * MDSecondaryPort
     *
     * @return the MdSecondaryPort field
     */
    public MdSecondaryPortField mdSecondaryPort() {
        return mdSecondaryPort;
    }

    /**
     * MinQty
     *
     * @return the MinQty field
     */
    public MinQtyField minQty() {
        return minQty;
    }

    /**
     * LotSize
     *
     * @return the LotSize field
     */
    public LotSizeField lotSize() {
        return lotSize;
    }

    /**
     * ExDestination
     *
     * @return the ExDestination field
     */
    public ExDestinationField exDestination() {
        return exDestination;
    }

    /**
     * MarketSegmentID
     *
     * @return the MarketSegmentId field
     */
    public MarketSegmentIdField marketSegmentId() {
        return marketSegmentId;
    }

    /**
     * MDSubBookType
     *
     * @return the MdSubBookTypeOptional field
     */
    public MdSubBookTypeOptionalField mdSubBookTypeOptional() {
        return mdSubBookTypeOptional;
    }

    /**
     * SecurityResponseType
     *
     * @return the SecurityResponseType field
     */
    public SecurityResponseTypeField securityResponseType() {
        return securityResponseType;
    }

    /**
     * SecurityRejectReason
     *
     * @return the SecurityRejectReason field
     */
    public SecurityRejectReasonField securityRejectReason() {
        return securityRejectReason;
    }

    /**
     * TimedOrderMinDuration
     *
     * @return the TimedOrderMinDuration field
     */
    public TimedOrderMinDurationField timedOrderMinDuration() {
        return timedOrderMinDuration;
    }

    /**
     * TimedOrderMaxDuration
     *
     * @return the TimedOrderMaxDuration field
     */
    public TimedOrderMaxDurationField timedOrderMaxDuration() {
        return timedOrderMaxDuration;
    }

    /**
     * MinimumQuoteLife
     *
     * @return the MinimumQuoteLife field
     */
    public MinimumQuoteLifeField minimumQuoteLife() {
        return minimumQuoteLife;
    }

    /**
     * MinIcebergOrderTipSize
     *
     * @return the MinIcebergOrderTipSize field
     */
    public MinIcebergOrderTipSizeField minIcebergOrderTipSize() {
        return minIcebergOrderTipSize;
    }

    /**
     * MaxIcebergOrderTipSize
     *
     * @return the MaxIcebergOrderTipSize field
     */
    public MaxIcebergOrderTipSizeField maxIcebergOrderTipSize() {
        return maxIcebergOrderTipSize;
    }

    /**
     * RatePrecisionGrp Block
     *
     * @return the SecurityDefinitionMessageRatePrecisionGrpGroups record
     */
    public SecurityDefinitionMessageRatePrecisionGrpGroups securityDefinitionMessageRatePrecisionGrpGroups() {
        return securityDefinitionMessageRatePrecisionGrpGroups;
    }

    /**
     * SecAltIDGrp Block
     *
     * @return the SecurityDefinitionMessageSecAltIDGrpGroups record
     */
    public SecurityDefinitionMessageSecAltIDGrpGroups securityDefinitionMessageSecAltIDGrpGroups() {
        return securityDefinitionMessageSecAltIDGrpGroups;
    }

    /**
     * LegsGrp Block
     *
     * @return the SecurityDefinitionMessageLegsGrpGroups record
     */
    public SecurityDefinitionMessageLegsGrpGroups securityDefinitionMessageLegsGrpGroups() {
        return securityDefinitionMessageLegsGrpGroups;
    }

    /**
     * IcebergTipDelayGrp Block
     *
     * @return the SecurityDefinitionMessageIcebergTipDelayGrpGroups record
     */
    public SecurityDefinitionMessageIcebergTipDelayGrpGroups securityDefinitionMessageIcebergTipDelayGrpGroups() {
        return securityDefinitionMessageIcebergTipDelayGrpGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + securityDefinitionMessageRatePrecisionGrpGroups.byteLength() - SecurityDefinitionMessageRatePrecisionGrpGroups.MINIMUM_BYTE_LENGTH + securityDefinitionMessageSecAltIDGrpGroups.byteLength() - SecurityDefinitionMessageSecAltIDGrpGroups.MINIMUM_BYTE_LENGTH + securityDefinitionMessageLegsGrpGroups.byteLength() - SecurityDefinitionMessageLegsGrpGroups.MINIMUM_BYTE_LENGTH + securityDefinitionMessageIcebergTipDelayGrpGroups.byteLength() - SecurityDefinitionMessageIcebergTipDelayGrpGroups.MINIMUM_BYTE_LENGTH;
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

        int cursor = offset;
        if (!applId.parse(data, cursor)) {
            return false;
        }
        cursor += ApplIdField.BYTE_LENGTH;
        if (!applSeqNo.parse(data, cursor)) {
            return false;
        }
        cursor += ApplSeqNoField.BYTE_LENGTH;
        if (!lastRptRequested.parse(data, cursor)) {
            return false;
        }
        cursor += LastRptRequestedField.BYTE_LENGTH;
        if (!securityStatus.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityStatusField.BYTE_LENGTH;
        if (!securityType.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityTypeField.BYTE_LENGTH;
        if (!settlType.parse(data, cursor)) {
            return false;
        }
        cursor += SettlTypeField.BYTE_LENGTH;
        if (!settlDate.parse(data, cursor)) {
            return false;
        }
        cursor += SettlDateField.BYTE_LENGTH;
        if (!fixingDate.parse(data, cursor)) {
            return false;
        }
        cursor += FixingDateField.BYTE_LENGTH;
        if (!currency1.parse(data, cursor)) {
            return false;
        }
        cursor += Currency1Field.BYTE_LENGTH;
        if (!currency2.parse(data, cursor)) {
            return false;
        }
        cursor += Currency2Field.BYTE_LENGTH;
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!bookDepthPriceThreshold.parse(data, cursor)) {
            return false;
        }
        cursor += BookDepthPriceThresholdField.BYTE_LENGTH;
        if (!depthOfBook.parse(data, cursor)) {
            return false;
        }
        cursor += DepthOfBookField.BYTE_LENGTH;
        if (!mdPrimaryPort.parse(data, cursor)) {
            return false;
        }
        cursor += MdPrimaryPortField.BYTE_LENGTH;
        if (!mdSecondaryPort.parse(data, cursor)) {
            return false;
        }
        cursor += MdSecondaryPortField.BYTE_LENGTH;
        if (!minQty.parse(data, cursor)) {
            return false;
        }
        cursor += MinQtyField.BYTE_LENGTH;
        if (!lotSize.parse(data, cursor)) {
            return false;
        }
        cursor += LotSizeField.BYTE_LENGTH;
        if (!exDestination.parse(data, cursor)) {
            return false;
        }
        cursor += ExDestinationField.BYTE_LENGTH;
        if (!marketSegmentId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketSegmentIdField.BYTE_LENGTH;
        if (!mdSubBookTypeOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MdSubBookTypeOptionalField.BYTE_LENGTH;
        if (!securityResponseType.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityResponseTypeField.BYTE_LENGTH;
        if (!securityRejectReason.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityRejectReasonField.BYTE_LENGTH;
        if (!timedOrderMinDuration.parse(data, cursor)) {
            return false;
        }
        cursor += TimedOrderMinDurationField.BYTE_LENGTH;
        if (!timedOrderMaxDuration.parse(data, cursor)) {
            return false;
        }
        cursor += TimedOrderMaxDurationField.BYTE_LENGTH;
        if (!minimumQuoteLife.parse(data, cursor)) {
            return false;
        }
        cursor += MinimumQuoteLifeField.BYTE_LENGTH;
        if (!minIcebergOrderTipSize.parse(data, cursor)) {
            return false;
        }
        cursor += MinIcebergOrderTipSizeField.BYTE_LENGTH;
        if (!maxIcebergOrderTipSize.parse(data, cursor)) {
            return false;
        }
        cursor += MaxIcebergOrderTipSizeField.BYTE_LENGTH;
        if (!securityDefinitionMessageRatePrecisionGrpGroups.parseFrom(data, cursor, end - 24)) {
            return false;
        }
        cursor += securityDefinitionMessageRatePrecisionGrpGroups.byteLength();
        if (end - cursor < 24) {
            return false;
        }
        if (!securityDefinitionMessageSecAltIDGrpGroups.parseFrom(data, cursor, end - 16)) {
            return false;
        }
        cursor += securityDefinitionMessageSecAltIDGrpGroups.byteLength();
        if (end - cursor < 16) {
            return false;
        }
        if (!securityDefinitionMessageLegsGrpGroups.parseFrom(data, cursor, end - 8)) {
            return false;
        }
        cursor += securityDefinitionMessageLegsGrpGroups.byteLength();
        if (end - cursor < 8) {
            return false;
        }
        if (!securityDefinitionMessageIcebergTipDelayGrpGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += securityDefinitionMessageIcebergTipDelayGrpGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = applId.encode(data, cursor);
        cursor = applSeqNo.encode(data, cursor);
        cursor = lastRptRequested.encode(data, cursor);
        cursor = securityStatus.encode(data, cursor);
        cursor = securityType.encode(data, cursor);
        cursor = settlType.encode(data, cursor);
        cursor = settlDate.encode(data, cursor);
        cursor = fixingDate.encode(data, cursor);
        cursor = currency1.encode(data, cursor);
        cursor = currency2.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = bookDepthPriceThreshold.encode(data, cursor);
        cursor = depthOfBook.encode(data, cursor);
        cursor = mdPrimaryPort.encode(data, cursor);
        cursor = mdSecondaryPort.encode(data, cursor);
        cursor = minQty.encode(data, cursor);
        cursor = lotSize.encode(data, cursor);
        cursor = exDestination.encode(data, cursor);
        cursor = marketSegmentId.encode(data, cursor);
        cursor = mdSubBookTypeOptional.encode(data, cursor);
        cursor = securityResponseType.encode(data, cursor);
        cursor = securityRejectReason.encode(data, cursor);
        cursor = timedOrderMinDuration.encode(data, cursor);
        cursor = timedOrderMaxDuration.encode(data, cursor);
        cursor = minimumQuoteLife.encode(data, cursor);
        cursor = minIcebergOrderTipSize.encode(data, cursor);
        cursor = maxIcebergOrderTipSize.encode(data, cursor);
        cursor = securityDefinitionMessageRatePrecisionGrpGroups.encode(data, cursor);
        cursor = securityDefinitionMessageSecAltIDGrpGroups.encode(data, cursor);
        cursor = securityDefinitionMessageLegsGrpGroups.encode(data, cursor);
        cursor = securityDefinitionMessageIcebergTipDelayGrpGroups.encode(data, cursor);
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
        securityDefinitionMessageRatePrecisionGrpGroups.clear();
        securityDefinitionMessageSecAltIDGrpGroups.clear();
        securityDefinitionMessageLegsGrpGroups.clear();
        securityDefinitionMessageIcebergTipDelayGrpGroups.clear();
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
        if (!securityDefinitionMessageRatePrecisionGrpGroups.isRecognized()) {
            return false;
        }
        if (!securityDefinitionMessageSecAltIDGrpGroups.isRecognized()) {
            return false;
        }
        if (!securityDefinitionMessageLegsGrpGroups.isRecognized()) {
            return false;
        }
        return securityDefinitionMessageIcebergTipDelayGrpGroups.isRecognized();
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
        if (!securityDefinitionMessageRatePrecisionGrpGroups.isValid()) {
            return false;
        }
        if (!securityDefinitionMessageSecAltIDGrpGroups.isValid()) {
            return false;
        }
        if (!securityDefinitionMessageLegsGrpGroups.isValid()) {
            return false;
        }
        if (!securityDefinitionMessageIcebergTipDelayGrpGroups.isValid()) {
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
        if (!applId.isDecoded()) {
            return Optional.of(applId);
        }
        if (!applSeqNo.isDecoded()) {
            return Optional.of(applSeqNo);
        }
        if (!lastRptRequested.isDecoded()) {
            return Optional.of(lastRptRequested);
        }
        if (!securityStatus.isDecoded()) {
            return Optional.of(securityStatus);
        }
        if (!securityType.isDecoded()) {
            return Optional.of(securityType);
        }
        if (!settlType.isDecoded()) {
            return Optional.of(settlType);
        }
        if (!settlDate.isDecoded()) {
            return Optional.of(settlDate);
        }
        if (!fixingDate.isDecoded()) {
            return Optional.of(fixingDate);
        }
        if (!currency1.isDecoded()) {
            return Optional.of(currency1);
        }
        if (!currency2.isDecoded()) {
            return Optional.of(currency2);
        }
        if (!symbol.isDecoded()) {
            return Optional.of(symbol);
        }
        if (!bookDepthPriceThreshold.isDecoded()) {
            return Optional.of(bookDepthPriceThreshold);
        }
        if (!depthOfBook.isDecoded()) {
            return Optional.of(depthOfBook);
        }
        if (!mdPrimaryPort.isDecoded()) {
            return Optional.of(mdPrimaryPort);
        }
        if (!mdSecondaryPort.isDecoded()) {
            return Optional.of(mdSecondaryPort);
        }
        if (!minQty.isDecoded()) {
            return Optional.of(minQty);
        }
        if (!lotSize.isDecoded()) {
            return Optional.of(lotSize);
        }
        if (!exDestination.isDecoded()) {
            return Optional.of(exDestination);
        }
        if (!marketSegmentId.isDecoded()) {
            return Optional.of(marketSegmentId);
        }
        if (!mdSubBookTypeOptional.isDecoded()) {
            return Optional.of(mdSubBookTypeOptional);
        }
        if (!securityResponseType.isDecoded()) {
            return Optional.of(securityResponseType);
        }
        if (!securityRejectReason.isDecoded()) {
            return Optional.of(securityRejectReason);
        }
        if (!timedOrderMinDuration.isDecoded()) {
            return Optional.of(timedOrderMinDuration);
        }
        if (!timedOrderMaxDuration.isDecoded()) {
            return Optional.of(timedOrderMaxDuration);
        }
        if (!minimumQuoteLife.isDecoded()) {
            return Optional.of(minimumQuoteLife);
        }
        if (!minIcebergOrderTipSize.isDecoded()) {
            return Optional.of(minIcebergOrderTipSize);
        }
        if (!maxIcebergOrderTipSize.isDecoded()) {
            return Optional.of(maxIcebergOrderTipSize);
        }
        if (!securityDefinitionMessageRatePrecisionGrpGroups.isDecoded()) {
            return securityDefinitionMessageRatePrecisionGrpGroups.failedAt();
        }
        if (!securityDefinitionMessageSecAltIDGrpGroups.isDecoded()) {
            return securityDefinitionMessageSecAltIDGrpGroups.failedAt();
        }
        if (!securityDefinitionMessageLegsGrpGroups.isDecoded()) {
            return securityDefinitionMessageLegsGrpGroups.failedAt();
        }
        if (!securityDefinitionMessageIcebergTipDelayGrpGroups.isDecoded()) {
            return securityDefinitionMessageIcebergTipDelayGrpGroups.failedAt();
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
            case "ApplId" -> Optional.of(applId);
            case "ApplSeqNo" -> Optional.of(applSeqNo);
            case "LastRptRequested" -> Optional.of(lastRptRequested);
            case "SecurityStatus" -> Optional.of(securityStatus);
            case "SecurityType" -> Optional.of(securityType);
            case "SettlType" -> Optional.of(settlType);
            case "SettlDate" -> Optional.of(settlDate);
            case "FixingDate" -> Optional.of(fixingDate);
            case "Currency1" -> Optional.of(currency1);
            case "Currency2" -> Optional.of(currency2);
            case "Symbol" -> Optional.of(symbol);
            case "BookDepthPriceThreshold" -> Optional.of(bookDepthPriceThreshold);
            case "DepthOfBook" -> Optional.of(depthOfBook);
            case "MdPrimaryPort" -> Optional.of(mdPrimaryPort);
            case "MdSecondaryPort" -> Optional.of(mdSecondaryPort);
            case "MinQty" -> Optional.of(minQty);
            case "LotSize" -> Optional.of(lotSize);
            case "ExDestination" -> Optional.of(exDestination);
            case "MarketSegmentId" -> Optional.of(marketSegmentId);
            case "MdSubBookTypeOptional" -> Optional.of(mdSubBookTypeOptional);
            case "SecurityResponseType" -> Optional.of(securityResponseType);
            case "SecurityRejectReason" -> Optional.of(securityRejectReason);
            case "TimedOrderMinDuration" -> Optional.of(timedOrderMinDuration);
            case "TimedOrderMaxDuration" -> Optional.of(timedOrderMaxDuration);
            case "MinimumQuoteLife" -> Optional.of(minimumQuoteLife);
            case "MinIcebergOrderTipSize" -> Optional.of(minIcebergOrderTipSize);
            case "MaxIcebergOrderTipSize" -> Optional.of(maxIcebergOrderTipSize);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecurityDefinitionMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(securityDefinitionMessageRatePrecisionGrpGroups.diffFields(message.securityDefinitionMessageRatePrecisionGrpGroups));
        changed.addAll(securityDefinitionMessageSecAltIDGrpGroups.diffFields(message.securityDefinitionMessageSecAltIDGrpGroups));
        changed.addAll(securityDefinitionMessageLegsGrpGroups.diffFields(message.securityDefinitionMessageLegsGrpGroups));
        changed.addAll(securityDefinitionMessageIcebergTipDelayGrpGroups.diffFields(message.securityDefinitionMessageIcebergTipDelayGrpGroups));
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
            securityDefinitionMessageRatePrecisionGrpGroups.toFormattedString(builder, options);
            builder.append(", ");
            securityDefinitionMessageSecAltIDGrpGroups.toFormattedString(builder, options);
            builder.append(", ");
            securityDefinitionMessageLegsGrpGroups.toFormattedString(builder, options);
            builder.append(", ");
            securityDefinitionMessageIcebergTipDelayGrpGroups.toFormattedString(builder, options);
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
        securityDefinitionMessageRatePrecisionGrpGroups.toFormattedString(builder, nested);
        securityDefinitionMessageSecAltIDGrpGroups.toFormattedString(builder, nested);
        securityDefinitionMessageLegsGrpGroups.toFormattedString(builder, nested);
        securityDefinitionMessageIcebergTipDelayGrpGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof SecurityDefinitionMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && securityDefinitionMessageRatePrecisionGrpGroups.equals(message.securityDefinitionMessageRatePrecisionGrpGroups) && securityDefinitionMessageSecAltIDGrpGroups.equals(message.securityDefinitionMessageSecAltIDGrpGroups) && securityDefinitionMessageLegsGrpGroups.equals(message.securityDefinitionMessageLegsGrpGroups) && securityDefinitionMessageIcebergTipDelayGrpGroups.equals(message.securityDefinitionMessageIcebergTipDelayGrpGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, securityDefinitionMessageRatePrecisionGrpGroups, securityDefinitionMessageSecAltIDGrpGroups, securityDefinitionMessageLegsGrpGroups, securityDefinitionMessageIcebergTipDelayGrpGroups);
    }
}
